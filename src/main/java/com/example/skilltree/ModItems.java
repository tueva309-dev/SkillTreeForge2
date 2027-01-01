package com.example.skilltree;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, SkillTreeMod.MODID);

    public static final RegistryObject<Item> ASSASSIN_BLADE = ITEMS.register("assassin_blade",
        () -> new SwordItem(Tiers.IRON, 2, -1.6F, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WARRIOR_GREATSWORD = ITEMS.register("warrior_greatsword",
        () -> new SwordItem(Tiers.DIAMOND, 4, -2.8F, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MAGE_FOCUS = ITEMS.register("mage_focus",
        () -> new SwordItem(Tiers.GOLD, 1, -2.2F, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> RANGER_BOW = ITEMS.register("ranger_bow",
        () -> new BowItem(new Item.Properties().durability(480)));
    public static final RegistryObject<Item> MINER_PICKAXE = ITEMS.register("miner_pickaxe",
        () -> new PickaxeItem(Tiers.IRON, 1, -2.8F, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ALCHEMIST_CATALYST = ITEMS.register("alchemist_catalyst",
        () -> new Item(new Item.Properties().stacksTo(1)));

    private ModItems() {}
}
