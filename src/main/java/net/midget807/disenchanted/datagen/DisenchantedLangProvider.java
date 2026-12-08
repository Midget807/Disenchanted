package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTextUtil;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class DisenchantedLangProvider extends FabricLanguageProvider {
    public DisenchantedLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        DisenchantedItems.ITEMS.forEach((identifier, item) -> {
            String output = DisenchantedTextUtil.convertPathNameToName(identifier.getPath());
            translationBuilder.add(item, output);
        });

        addSmithingTooltips(translationBuilder, "diamond_upgrade.applies_to", "Iron Equipment");
        addSmithingTooltips(translationBuilder, "diamond_upgrade.ingredients", "Heavy Crystal");
        addSmithingTooltips(translationBuilder, "diamond_upgrade.base_slot_description", "Add iron armor, weapon, or tool");
        addSmithingTooltips(translationBuilder, "diamond_upgrade.additional_description", "Add Heavy Crystal");

        addSmithingTooltips(translationBuilder, "netherite_upgrade.applies_to", "Iron Equipment");
        addSmithingTooltips(translationBuilder, "netherite_upgrade.ingredients", "Netherite Ingot");
        addSmithingTooltips(translationBuilder, "netherite_upgrade.base_slot_description", "Add iron armor, weapon, or tool");
        addSmithingTooltips(translationBuilder, "netherite_upgrade.additional_description", "Add Netherite Ingot");


        addLore(translationBuilder, "overworld_tablet", "Holds the artisanal secret of alloying iron with dense crystal.\\n\\nUpgrades Iron gear to Diamond.\\n\\n");
        addLore(translationBuilder, "underworld_tablet", "Holds the ancient secret of smithing with the Forbidden Alloy.\\n\\nUpgrades Iron gear to Netherite.\\n\\n");

        addLore(translationBuilder, "harvest_tablet_fragment", "A fragment of knowledge which manifests in bountiful harvests.\\n\\nHas a small chance of dropping when harvesting crops or fishing in open waters.\\n\\nOne half of an Overworld Tablet.\\n\\n");
        addLore(translationBuilder, "vault_tablet_fragment", "A fragment of knowledge, long lost deep underground.\\n\\nFound primarily in trial chambers, or elsewhere in underground chests.\\n\\nOne half of an Overworld Tablet.\\n\\n");
        addLore(translationBuilder, "fortress_tablet_fragment", "A fragment of knowledge, stolen and stashed in nether fortresses.\\n\\nFound in fortress chests or dropped by Wither Skeletons.\\n\\nOne half of an Underworld Tablet.\\n\\n");
        addLore(translationBuilder, "bastion_tablet_fragment", "A fragment of knowledge, entrusted upon the Piglins.\\n\\nBarter with Piglins or raid bastion chests to find this fragment.\\n\\nOne half of an Underworld Tablet.\\n\\n");



        addLore(translationBuilder, "villager_invite", "A Villager's request to settle with you. Spawns a Villager. \\n");
        addLore(translationBuilder, "goat_horn", "Upon blowing the horn, all players in a 5 block radius receive strength 1 for 60 seconds. Has a 5 minute cooldown.\\n");

        addLore(translationBuilder, "abyssopalegic_shard", "Holds the enchanted power of Scylla.");
        addLore(translationBuilder, "infernal_shard", "Holds the enchanted power of the Draconian Edge.");
        addLore(translationBuilder, "fractured_shard", "Holds the enchanted power of the Sky Fracture.");
        addLore(translationBuilder, "aerialite_shard", "Holds the enchanted power of the Aerialite Mace.");
        addLore(translationBuilder, "crystallised_affinity", "Brimming with ancient power of enchantments.");

        addLore(translationBuilder, "scylla", "The Fang of an Ancient Sea Creature.\\n\\nHadal Blight\\nApplies Poison for 3s.\\nAbyssal Mark\\On Every 5th Consecutive Hit, Deals Double Damage and Pulls Victim Towards You.\\nEutrophication\\nApplies Weakness to Entities in Water Within a 5 Block Radius.");
        addLore(translationBuilder, "draconian_edge", "The Eternal Flame.\\n\\nScorch - Removes 1min of Fire Resistance per hit.\\nGain Permanent Fire Resistance.\\n\\nVermillion Veil - When Falling Below 3 Hearts, Gain Resistance 2.");
        //addLore(translationBuilder, "overworld_tablet_line2", "Contains the artisanal secret of");
        //addLore(translationBuilder, "overworld_tablet_line3", "alloying iron with dense crystal");

        translationBuilder.add("container.disenchanted.fletching", "Fletching");
        translationBuilder.add("container.disenchanted.fletching.missing_base_tooltip", "Add A Base");

        addProgressionAdvancement(translationBuilder, "root", "Disenchanted", "And so it begins...");
        addProgressionAdvancement(translationBuilder, "stone_age", "Stone Age", "Mine stone with a wooden pickaxe");
        addProgressionAdvancement(translationBuilder, "iron_age", "Acquire Hardware", "Smelt your first iron ingot");

        addProgressionAdvancement(translationBuilder, "decent_tools", "Decent Tools", "Obtain an iron pickaxe");
        addProgressionAdvancement(translationBuilder, "rudimentary_armour", "Rudimentary Armour", "Craft chainmail armour");

        addProgressionAdvancement(translationBuilder, "diamonds", "Diamonds", "Acquire diamonds");
        addProgressionAdvancement(translationBuilder, "improved_armour", "Improved Armour", "Craft stronger iron armour from reinforced iron plating");

        addProgressionAdvancement(translationBuilder, "volcanic_glass", "Volcanic Glass", "Obtain obsidian (an iron pickaxe now works too!)");
        addProgressionAdvancement(translationBuilder, "the_underworld", "We Need to Go Deeper", "Build, light, and enter a Nether Portal");

        addProgressionAdvancement(translationBuilder, "overworld_tablet", "Knowledge of the Artisans", "Obtain an Overworld Tablet by combining two tablet fragments");
        addProgressionAdvancement(translationBuilder, "paladins_armour", "Paladin's Armour", "Smith diamond armour using an Overworld Tablet and a Heavy Crystal");
        addProgressionAdvancement(translationBuilder, "tools_of_the_heavens", "Tools of the Heavens", "Smith diamond tools, which have innate silk touch");

        addProgressionAdvancement(translationBuilder, "underworld_tablet", "Knowledge of the Ancients", "Obtain an Underworld Tablet by combining two tablet fragments");
        addProgressionAdvancement(translationBuilder, "titans_armour", "Titan's Armour", "Smith netherite armour using an Underworld Tablet and a Netherite Ingot");
        addProgressionAdvancement(translationBuilder, "tools_of_the_underworld", "Tools of the Underworld", "Smith netherite tools, the best tools of them all");

        addMythicsAdvancement(translationBuilder, "root", "Mythics", "The most powerful weapons await you");
        addMythicsAdvancement(translationBuilder, "sky_fracture", "Spear of the Cosmos", "Wield the Sky Fracture");
        addMythicsAdvancement(translationBuilder, "aerolite_mace", "Mace of the Heavens", "Wield the Aerolite Mace");
        addMythicsAdvancement(translationBuilder, "scylla", "Dagger of the Deep Sea", "Wield Scylla's Blade");
        addMythicsAdvancement(translationBuilder, "draconian_edge", "Sword of the Inferno", "Wield the Draconian Edge");
    }

    /** Adds translation for Smithing Template tooltips. Uses the prepended string of <blockquote><pre>"item.disenchanted.smithing_template."</pre></blockquote>. <br>
     * Example:
     * <blockquote><pre>
     *     "item.disenchanted.smithing_template.diamond_upgrade.applies_to"
     * </pre></blockquote>
     * @param append The details of the translation key following aforementioned prepended string. Note: do not add the "." at the start of this argument.
     * @param translation The output translation.
     * */
    public static void addSmithingTooltips(TranslationBuilder translationBuilder, String append, String translation) {
        translationBuilder.add("item.disenchanted.smithing_template.".concat(append), translation);
    }

    /** Adds translation for Disenchanted's custom lore.
     *
     * @param translationBuilder translationBuilder
     * @param append The id of the lore translation
     * @param translation Content of the translation.
     */
    public static void addLore(TranslationBuilder translationBuilder, String append, String translation) {
        translationBuilder.add("item.disenchanted.lore.".concat(append), translation);
    }

    /** Adds translation for Disenchanted's custom progression advancements. Defines both a title and description for a given advancement under the following translation key: <blockquote><pre>advancements.progression.[append]</pre></blockquote>
     * @param translationBuilder translationBuilder
     * @param append The id of the advancement, eg "decent_tools"
     * @param title The title of the Advancement, eg "Decent Tools"
     * @param description The description of the Advancement, eg "Obtain an Iron Pickaxe"
     */
    public static void addProgressionAdvancement(TranslationBuilder translationBuilder, String append, String title, String description) {
        translationBuilder.add("advancements.disenchanted.progression.".concat(append).concat(".title"), title);
        translationBuilder.add("advancements.disenchanted.progression.".concat(append).concat(".description"), description);
    }

    /** Adds translation for Disenchanted's custom mythics advancements. Defines both a title and description for a given advancement under the following translation key: <blockquote><pre>advancements.progression.[append]</pre></blockquote>
     * @param translationBuilder translationBuilder
     * @param append The id of the advancement, eg "decent_tools"
     * @param title The title of the Advancement, eg "Decent Tools"
     * @param description The description of the Advancement, eg "Obtain an Iron Pickaxe"
     */
    public static void addMythicsAdvancement(TranslationBuilder translationBuilder, String append, String title, String description) {
        translationBuilder.add("advancements.disenchanted.mythics.".concat(append).concat(".title"), title);
        translationBuilder.add("advancements.disenchanted.mythics.".concat(append).concat(".description"), description);
    }


}
