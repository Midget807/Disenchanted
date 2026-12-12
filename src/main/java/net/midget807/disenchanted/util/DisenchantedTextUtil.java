package net.midget807.disenchanted.util;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DisenchantedTextUtil {
    /** Converts the path of an identifier to capitalized words. <br>
     * <br>
     * Example:
     * <blockquote><pre>
     *     "disenchanted:overworld_tablet" -> "Overworld Tablet"
     * </pre></blockquote>
     * <br>
     * Note: This method takes the entire path.
     * */
    public static String convertPathNameToName(String pathName) {
        List<String> parts = Arrays.asList(pathName.split("_"));
        List<String> upperCaseParts = new ArrayList<>();
        parts.forEach(part -> upperCaseParts.add(part.substring(0, 1).toUpperCase() + part.substring(1)));
        return String.join(" ", upperCaseParts);
    }

    public static final int MAX_WRAPPED_TOOLTIP_CHAR_LENGTH = 40;

    /** Wraps a single line of text to {@link DisenchantedTextUtil#MAX_WRAPPED_TOOLTIP_CHAR_LENGTH} characters long.
     * Also includes a way to line break using {@code \\n} to indicate a line break. <br>
     * Note: {@code \\n} needs to be its own word.<br>
     * This method specifically allows wrapped {@link Component} with multiple styles within.<br>
     * Example: <br>
     * <blockquote><pre>
     *     "Dummy text with line breaks. \\n This is awesome! \\n \\n It even allows empty lines!!"
     * </pre></blockquote> <br>
     * Output: <br>
     * <blockquote><pre>
     *     "Dummy text with line breaks."
     *     "This is awesome!"
     *
     *     "It even allows empty lines!!"
     * </pre></blockquote>
     *
     * @see #getWrappedText(List text)
     * */
    public static List<MutableComponent> getWrappedText(Component text) {
        List<MutableComponent> lines = new ArrayList<>();
        List<MutableComponent> words = new ArrayList<>();

        List<Component> siblings = text.getSiblings();
        for (Component sibling : siblings) {
            Style style = sibling.getStyle();
            String siblingText = sibling.getString();
            List<String> siblingWords = new ArrayList<>();
            Matcher matcher = Pattern.compile("\\S+\\s*").matcher(siblingText);
            while (matcher.find()) {
                siblingWords.add(matcher.group());
            }
            for (String word : siblingWords) {
                words.add(Component.literal(word).withStyle(style));
            }
        }
        MutableComponent line = Component.empty();
        for (MutableComponent word : words) {
            if (word.getString().trim().matches("\\\\n")) {
                if (line.getString().isEmpty()) {
                    lines.add(Component.literal(" "));
                } else {
                    lines.add(line);
                }
                line = Component.empty();
            } else {
                if (line.getString().length() + word.getString().length() > MAX_WRAPPED_TOOLTIP_CHAR_LENGTH) {
                    lines.add(line);
                    line = Component.empty();
                }
                line.append(word);
            }
        }
        if (!line.getString().isEmpty()) {
            lines.add(line);
        }

        return lines;
    }

    /** Wraps a list of texts to {@link DisenchantedTextUtil#MAX_WRAPPED_TOOLTIP_CHAR_LENGTH} characters long.
     * Also includes a way to line break using '\\n' to indicate a line break. <br>
     * Example: <br>
     * <blockquote><pre>
     *     List.of("Dummy text with line breaks.", "\\n This is awesome! \\n", "\\n It even allows empty lines!!");
     * </pre></blockquote> <br>
     * Output: <br>
     * <blockquote><pre>
     *     "Dummy text with line breaks."
     *     "This is awesome!"
     *
     *     "It even allows empty lines!!"
     * </pre></blockquote>
     *
     * @see #getWrappedText(Component text)
     * */
    public static List<MutableComponent> getWrappedText(List<MutableComponent> text) {
        MutableComponent fullText = Component.empty();
        text.forEach(fullText::append);
        return getWrappedText(fullText);
    }


    public static List<MutableComponent> createColorLerpedText(List<MutableComponent> text, int startColor, int endColor) {
        List<MutableComponent> wrappedText = getWrappedText(text);
        String rawFullText = "";
        for (MutableComponent line : wrappedText) {
            if (line.getString().isEmpty() || line.getString().isBlank()) {
                rawFullText = rawFullText.concat(" ");
            } else {
                rawFullText = rawFullText.concat(line.getString());
            }
        }
        int totalCharLength = rawFullText.length();
        float[] startRGB = DisenchantedUtil.convertHexToColor(startColor);
        float[] endRGB = DisenchantedUtil.convertHexToColor(endColor);
        float[] deltaRGB = new float[]{
                endRGB[0] - startRGB[0],
                endRGB[1] - startRGB[1],
                endRGB[2] - startRGB[2],
        };
        float[] stepRGB = new float[]{
                deltaRGB[0] / totalCharLength,
                deltaRGB[1] / totalCharLength,
                deltaRGB[2] / totalCharLength,
        };
        float[] colorRGB = new float[] {
                startRGB[0],
                startRGB[1],
                startRGB[2],
        };
        int color = DisenchantedUtil.convertColorToHex(startRGB[0], startRGB[1], startRGB[2]);

        // Holds all the colored lines.
        List<MutableComponent> coloredLines = new ArrayList<>();
        MutableComponent coloredLine = Component.empty();
        for (MutableComponent line : wrappedText) {
            List<Component> siblings = line.getSiblings();

            // Holds the colored siblings for a line.
            List<MutableComponent> coloredSiblings = new ArrayList<>();
            MutableComponent coloredSibling = Component.empty();
            for (Component sibling : siblings) {
                // Collects the characters in a sibling.
                Style siblingStyle = sibling.getStyle();
                List<String> siblingChars = new ArrayList<>();
                Matcher matcher = Pattern.compile("\\S\\s*").matcher(sibling.getString());
                while (matcher.find()) {
                    siblingChars.add(matcher.group());
                }

                // Holds the colored characters for a sibling within a line.
                List<MutableComponent> coloredSiblingChars = new ArrayList<>();
                for (String siblingChar : siblingChars) {
                    // Color a character
                    Style style = siblingStyle.withColor(color);
                    MutableComponent charComponent = Component.literal(siblingChar).withStyle(style);
                    coloredSiblingChars.add(charComponent);

                    // Updates color for next character.
                    colorRGB = new float[]{
                            colorRGB[0] + stepRGB[0],
                            colorRGB[1] + stepRGB[1],
                            colorRGB[2] + stepRGB[2],
                    };
                    color = DisenchantedUtil.convertColorToHex(colorRGB[0], colorRGB[1], colorRGB[2]);
                }

                coloredSiblingChars.forEach(coloredSibling::append);
                coloredSiblings.add(coloredSibling);
            }

            coloredSiblings.forEach(coloredLine::append);
            coloredLines.add(coloredLine);
        }

        return wrappedText;
    }
    public static MutableComponent createColorLerpedTextSingleton(List<MutableComponent> text, int startColor, int endColor) {
        List<MutableComponent> colorLerped = createColorLerpedText(text, startColor, endColor);
        MutableComponent merged = Component.empty();
        colorLerped.forEach(merged::append);
        return merged;
    }

    public static List<MutableComponent> createColorLerped(List<MutableComponent> listText, int startColor, int endColor) {
        List<MutableComponent> coloredCharacters = new ArrayList<>();

        MutableComponent text = Component.empty();
        listText.forEach(text::append);
        String usableText = text.getString().replaceAll("\\\\n", "");
        // total color change
        int totalCharLength = usableText.length();
        DisenchantedMain.LOGGER.info("usableText length: {}", totalCharLength);

        // Color lerping
        float[] startRGB = DisenchantedUtil.convertHexToColor(startColor);
        float[] endRGB = DisenchantedUtil.convertHexToColor(endColor);
        float[] deltaRGB = new float[]{
                endRGB[0] - startRGB[0],
                endRGB[1] - startRGB[1],
                endRGB[2] - startRGB[2],
        };
        float[] stepRGB = new float[]{
                deltaRGB[0] / totalCharLength,
                deltaRGB[1] / totalCharLength,
                deltaRGB[2] / totalCharLength,
        };
        float[] colorRGB = new float[] {
                startRGB[0],
                startRGB[1],
                startRGB[2],
        };
        int color = DisenchantedUtil.convertColorToHex(startRGB[0], startRGB[1], startRGB[2]);

        for (Component sibling : text.getSiblings()) {
            Style siblingStyle = sibling.getStyle();
            String siblingText = sibling.getString();
            List<String> siblingCharacters = new ArrayList<>();
            Matcher matcher = Pattern.compile("\\\\\\\\n\\\\s*|[^\\\\s]\\\\s*").matcher(siblingText);
            while (matcher.find()) {
                siblingCharacters.add(matcher.group());
            }
            for (String character : siblingCharacters) {
                if (character.contains("\\\\n")) continue;
                coloredCharacters.add(Component.literal(character).withStyle(siblingStyle.withColor(color)));

                colorRGB = new float[]{
                        colorRGB[0] + stepRGB[0],
                        colorRGB[1] + stepRGB[1],
                        colorRGB[2] + stepRGB[2],
                };
                color = DisenchantedUtil.convertColorToHex(colorRGB[0], colorRGB[1], colorRGB[2]);
            }
        }
        return coloredCharacters;
    }
}
