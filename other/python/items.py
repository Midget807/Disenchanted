#this script generates the methods to be used inside DefaultItemComponentListener because no way I'm typing all of those out manually :)

from pathlib import Path
from datetime import datetime

outputPath = Path(__file__).parent / "items_output.txt"

#define add here, in snake_case (item ids without the minecraft: prefix)
items_snake_case = [
    "bow",
    "brush",
    "carrot_on_a_stick",
    "copper_axe",
    "copper_hoe",
    "copper_pickaxe",
    "copper_shovel",
    "copper_spear",
    "copper_sword",
    "crossbow",
    "diamond_axe",
    "diamond_hoe",
    "diamond_pickaxe",
    "diamond_shovel",
    "diamond_spear",
    "diamond_sword",
    "fishing_rod",
    "flint_and_steel",
    "golden_axe",
    "golden_hoe",
    "golden_pickaxe",
    "golden_shovel",
    "golden_spear",
    "golden_sword",
    "iron_axe",
    "iron_hoe",
    "iron_pickaxe",
    "iron_shovel",
    "iron_spear",
    "iron_sword",
    "mace",
    "netherite_axe",
    "netherite_hoe",
    "netherite_pickaxe",
    "netherite_shovel",
    "netherite_spear",
    "netherite_sword",
    "shears",
    "shield",
    "stone_axe",
    "stone_hoe",
    "stone_pickaxe",
    "stone_shovel",
    "stone_spear",
    "stone_sword",
    "trident",
    "warped_fungus_on_a_stick",
    "wooden_axe",
    "wooden_hoe",
    "wooden_pickaxe",
    "wooden_shovel",
    "wooden_spear",
    "wooden_sword",
]

numberOfItems = len(items_snake_case)

ITEMS_UPPER_CASE = []
ItemsPascalCase = []

for i in range(len(items_snake_case)):
    ITEMS_UPPER_CASE.insert(i, items_snake_case[i].upper())

for i in range(len(items_snake_case)):
    ItemsPascalCase.insert(i, "".join(word.capitalize() for word in items_snake_case[i].split("_")))
    

with open(outputPath, "w", encoding="utf-8") as output:

    output.write("TO GO IN DefaultItemComponentEvents.MODIFY:\n")
    output.write("-------------------------------------------------------\n\n")

    for i in range(numberOfItems):
        output.write("context.modify(Items."+ITEMS_UPPER_CASE[i]+", builder -> modify"+ItemsPascalCase[i]+"(builder));\n")

    output.write("\n-------------------------------------------------------\n\n")
    output.write("METHODS TO GO BELOW:\n")
    output.write("\n-------------------------------------------------------\n\n")

    for i in range(numberOfItems):
        output.write("\n")
        output.write("private static void modify"+ItemsPascalCase[i]+"(DataComponentMap.Builder builder) {\n")
        output.write("\n\n")
        output.write("    builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);\n")
        output.write("}\n")

print("\n",datetime.now().strftime("%H:%M:%S"),"- Successfully wrote to output file",outputPath,"\nYippie!\n")