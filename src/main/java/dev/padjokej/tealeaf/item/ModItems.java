package dev.padjokej.tealeaf.item;

import dev.padjokej.tealeaf.TeaLeaf;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
    public static final Item TEA_CUP = registerItem("tea_cup", new Item(new Item.Settings()));

    public static final Item SPRUCE_TEALEAF = registerItem("spruce_tea_leaf", new SniffableItem(new Item.Settings()));
    public static final Item OAK_TEALEAF = registerItem("oak_tea_leaf", new SniffableItem(new Item.Settings()));
    public static final Item ACACIA_TEALEAF = registerItem("acacia_tea_leaf", new SniffableItem(new Item.Settings()));
    public static final Item JUNGLE_TEALEAF = registerItem("jungle_tea_leaf", new SniffableItem(new Item.Settings()));
    public static final Item BIRCH_TEALEAF = registerItem("birch_tea_leaf", new SniffableItem(new Item.Settings()));
    public static final Item DARK_OAK_TEALEAF = registerItem("dark_oak_tea_leaf",
            new SniffableItem(new Item.Settings()));
    public static final Item CHERRY_TEALEAF = registerItem("cherry_tea_leaf", new SniffableItem(new Item.Settings()));
    public static final Item MANGROVE_TEALEAF = registerItem("mangrove_tea_leaf",
            new SniffableItem(new Item.Settings()));

    public static final Item SPRUCE_TEA = registerItem("spruce_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item OAK_TEA = registerItem("oak_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item ACACIA_TEA = registerItem("acacia_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item JUNGLE_TEA = registerItem("jungle_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item BIRCH_TEA = registerItem("birch_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item DARK_OAK_TEA = registerItem("dark_oak_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item CHERRY_TEA = registerItem("cherry_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));
    public static final Item MANGROVE_TEA = registerItem("mangrove_tea",
            new DrinkableItem(new Item.Settings().recipeRemainder(ModItems.TEA_CUP)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, TeaLeaf.id(name), item);
    }

    public static void registerModItems() {
        TeaLeaf.LOGGER.debug("Registering Mod Items for TeaLeaf!");
    }
}
