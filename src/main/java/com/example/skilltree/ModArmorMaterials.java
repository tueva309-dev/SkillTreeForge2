package com.example.skilltree;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;

public enum ModArmorMaterials implements ArmorMaterial {
    WARRIOR("minecraft:diamond",35,new int[]{3,6,8,3},12,2.0F,0.1F),
    MAGE("minecraft:gold",22,new int[]{2,4,5,2},24,0.0F,0.0F),
    ARCHER("minecraft:leather",27,new int[]{2,5,6,2},18,0.5F,0.0F),
    ASSASSIN("minecraft:chainmail",24,new int[]{2,4,6,2},20,0.0F,0.0F),
    MINER("minecraft:iron",32,new int[]{3,5,7,3},10,1.0F,0.1F),
    ALCHEMIST("minecraft:leather",25,new int[]{2,4,5,2},22,0.0F,0.0F);
    private final String name; private final int durability; private final int[] defense; private final int enchantment; private final float toughness,knockback;
    ModArmorMaterials(String n,int d,int[] a,int e,float t,float k){name=n;durability=d;defense=a;enchantment=e;toughness=t;knockback=k;}
    @Override public int getDurabilityForType(ArmorItem.Type type){int[] m={13,15,16,11};return durability*m[type.getSlot().getIndex()];}
    @Override public int getDefenseForType(ArmorItem.Type type){return defense[type.getSlot().getIndex()];}
    @Override public int getEnchantmentValue(){return enchantment;}
    @Override public SoundEvent getEquipSound(){return SoundEvents.ARMOR_EQUIP_IRON;}
    @Override public Ingredient getRepairIngredient(){return Ingredient.of(Items.IRON_INGOT);}
    @Override public String getName(){return name;}
    @Override public float getToughness(){return toughness;}
    @Override public float getKnockbackResistance(){return knockback;}
}
