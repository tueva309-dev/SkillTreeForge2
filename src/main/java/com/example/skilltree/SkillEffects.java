package com.example.skilltree;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import java.util.UUID;
public class SkillEffects {
 private static final UUID VITALITY_ID=UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112");
 @SubscribeEvent public void playerTick(TickEvent.PlayerTickEvent e){
  if(e.phase!=TickEvent.Phase.END||e.player.level().isClientSide)return;
  var p=e.player;var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");
  if(u.getBoolean("MINER_HASTE")||u.getBoolean("MINER_FORTUNE"))p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,60,0,true,false));
  if(u.getBoolean("MINER_VEIN"))p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,60,1,true,false));
  if(u.getBoolean("ARCHER_HUNTER")||u.getBoolean("ASSASSIN_SHADOW")||u.getBoolean("MAGE_SPARK")||u.getBoolean("MAGE_MANA")||u.getBoolean("ARCHER_QUIVER")||u.getBoolean("ASSASSIN_REFLEX")||u.getBoolean("WARRIOR_CHARGE"))p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,60,0,true,false));
  if(u.getBoolean("WARRIOR_RAGE")||u.getBoolean("ARCHER_FOCUS")||u.getBoolean("ASSASSIN_POISON")||u.getBoolean("ALCHEMIST_CATALYST")||u.getBoolean("MAGE_OVERLOAD"))p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,60,0,true,false));
  if(u.getBoolean("MAGE_WARD")||u.getBoolean("ALCHEMIST_TONIC")||u.getBoolean("WARRIOR_SHIELD")||u.getBoolean("MINER_STONE_SKIN")||u.getBoolean("ALCHEMIST_PURIFY"))p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,60,0,true,false));
  if(u.getBoolean("ALCHEMIST_HEAL")||u.getBoolean("WARRIOR_REGEN"))p.addEffect(new MobEffectInstance(MobEffects.REGENERATION,60,0,true,false));
  if(u.getBoolean("MINER_LANTERN"))p.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,260,0,true,false));
  var attr=p.getAttribute(Attributes.MAX_HEALTH);
  if(attr!=null&&u.getBoolean("WARRIOR_VITALITY")&&attr.getModifier(VITALITY_ID)==null)attr.addPermanentModifier(new AttributeModifier(VITALITY_ID,"SkillTree vitality",4.0,AttributeModifier.Operation.ADDITION));
  String sub=t.getString("subclass");
  if(sub.equals("WARRIOR_GUARDIAN")||sub.equals("MAGE_ARCANIST")||sub.equals("ALCHEMIST_MEDIC"))p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,60,0,true,false));
  if(sub.equals("WARRIOR_BERSERKER")||sub.equals("MAGE_ELEMENTALIST")||sub.equals("ASSASSIN_DUELIST"))p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,60,0,true,false));
  if(sub.equals("ARCHER_SNIPER")||sub.equals("MINER_GEOLOGIST"))p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,60,0,true,false));
  if(sub.equals("ARCHER_RANGER")||sub.equals("ASSASSIN_PHANTOM")||sub.equals("MINER_DEEP_DELVER"))p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,60,0,true,false));
  if(sub.equals("ALCHEMIST_TRANSMUTER"))p.addEffect(new MobEffectInstance(MobEffects.REGENERATION,60,0,true,false));
 }
}