package net.midget807.disenchanted.util;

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
    public static List<MutableComponent> getWrappedText(MutableComponent text) {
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
     * @see #getWrappedText(MutableComponent text)
     * */
    public static List<MutableComponent> getWrappedText(List<MutableComponent> text) {
        MutableComponent fullText = Component.empty();
        text.forEach(fullText::append);
        return getWrappedText(fullText);
    }
}
