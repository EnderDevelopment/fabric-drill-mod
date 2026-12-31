package com.enderdevelopment.drillmod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class DrillMod implements ModInitializer {
    public static final String MOD_ID = "drillmod";
    public static final Item COPPER_DRILL = register("copper_drill", new DrillItem(new Item.Properties().durability(180), 0.25f));
    public static final Item GOLD_DRILL = register("gold_drill", new DrillItem(new Item.Properties().durability(64), 0.75f));
    public static final Item DIAMOND_DRILL = register("diamond_drill", new DrillItem(new Item.Properties().durability(1561), 1.25f));
    public static final Item EMERALD_DRILL = register("emerald_drill", new DrillItem(new Item.Properties().durability(1800), 1.5f));
    public static final Item NETHERITE_DRILL = register("netherite_drill", new DrillItem(new Item.Properties().durability(2031).fireResistant(), 2.0f));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
    }
}
