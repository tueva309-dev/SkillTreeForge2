package com.example.skilltree;

import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,SkillTreeMod.MODID);
 public static final RegistryObject<Item> ASSASSIN_BLADE=ITEMS.register("assassin_blade",()->new SwordItem(Tiers.IRON,2,-1.6F,new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> WARRIOR_GREATSWORD=ITEMS.register("warrior_greatsword",()->new SwordItem(Tiers.DIAMOND,4,-2.8F,new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> MAGE_FOCUS=ITEMS.register("mage_focus",()->new SwordItem(Tiers.GOLD,1,-2.2F,new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> RANGER_BOW=ITEMS.register("ranger_bow",()->new BowItem(new Item.Properties().durability(480)));
 public static final RegistryObject<Item> MINER_PICKAXE=ITEMS.register("miner_pickaxe",()->new PickaxeItem(Tiers.IRON,1,-2.8F,new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> ALCHEMIST_CATALYST=ITEMS.register("alchemist_catalyst",()->new Item(new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> WARRIOR_HELMET=armor("warrior_helmet",ModArmorMaterials.WARRIOR,ArmorItem.Type.HELMET);
 public static final RegistryObject<Item> WARRIOR_CHESTPLATE=armor("warrior_chestplate",ModArmorMaterials.WARRIOR,ArmorItem.Type.CHESTPLATE);
 public static final RegistryObject<Item> WARRIOR_LEGGINGS=armor("warrior_leggings",ModArmorMaterials.WARRIOR,ArmorItem.Type.LEGGINGS);
 public static final RegistryObject<Item> WARRIOR_BOOTS=armor("warrior_boots",ModArmorMaterials.WARRIOR,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> MAGE_HOOD=armor("mage_hood",ModArmorMaterials.MAGE,ArmorItem.Type.HELMET);
 public static final RegistryObject<Item> MAGE_ROBE=armor("mage_robe",ModArmorMaterials.MAGE,ArmorItem.Type.CHESTPLATE);
 public static final RegistryObject<Item> MAGE_LEGGINGS=armor("mage_leggings",ModArmorMaterials.MAGE,ArmorItem.Type.LEGGINGS);
 public static final RegistryObject<Item> MAGE_BOOTS=armor("mage_boots",ModArmorMaterials.MAGE,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> ARCHER_HOOD=armor("archer_hood",ModArmorMaterials.ARCHER,ArmorItem.Type.HELMET);
 public static final RegistryObject<Item> ARCHER_TUNIC=armor("archer_tunic",ModArmorMaterials.ARCHER,ArmorItem.Type.CHESTPLATE);
 public static final RegistryObject<Item> ARCHER_LEGGINGS=armor("archer_leggings",ModArmorMaterials.ARCHER,ArmorItem.Type.LEGGINGS);
 public static final RegistryObject<Item> ARCHER_BOOTS=armor("archer_boots",ModArmorMaterials.ARCHER,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> ASSASSIN_MASK=armor("assassin_mask",ModArmorMaterials.ASSASSIN,ArmorItem.Type.HELMET);
 public static final RegistryObject<Item> ASSASSIN_CHESTPLATE=armor("assassin_chestplate",ModArmorMaterials.ASSASSIN,ArmorItem.Type.CHESTPLATE);
 public static final RegistryObject<Item> ASSASSIN_LEGGINGS=armor("assassin_leggings",ModArmorMaterials.ASSASSIN,ArmorItem.Type.LEGGINGS);
 public static final RegistryObject<Item> ASSASSIN_BOOTS=armor("assassin_boots",ModArmorMaterials.ASSASSIN,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> MINER_HELMET=armor("miner_helmet",ModArmorMaterials.MINER,ArmorItem.Type.HELMET);
 public static final RegistryObject<Item> MINER_CHESTPLATE=armor("miner_chestplate",ModArmorMaterials.MINER,ArmorItem.Type.CHESTPLATE);
 public static final RegistryObject<Item> MINER_LEGGINGS=armor("miner_leggings",ModArmorMaterials.MINER,ArmorItem.Type.LEGGINGS);
 public static final RegistryObject<Item> MINER_BOOTS=armor("miner_boots",ModArmorMaterials.MINER,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> ALCHEMIST_GOGGLES=armor("alchemist_goggles",ModArmorMaterials.ALCHEMIST,ArmorItem.Type.HELMET);
 public static final RegistryObject<Item> ALCHEMIST_COAT=armor("alchemist_coat",ModArmorMaterials.ALCHEMIST,ArmorItem.Type.CHESTPLATE);
 public static final RegistryObject<Item> ALCHEMIST_LEGGINGS=armor("alchemist_leggings",ModArmorMaterials.ALCHEMIST,ArmorItem.Type.LEGGINGS);
 public static final RegistryObject<Item> ALCHEMIST_BOOTS=armor("alchemist_boots",ModArmorMaterials.ALCHEMIST,ArmorItem.Type.BOOTS);
 private static RegistryObject<Item> armor(String id,ModArmorMaterials material,ArmorItem.Type type){return ITEMS.register(id,()->new ArmorItem(material,type,new Item.Properties()));}
 private ModItems(){}
}
