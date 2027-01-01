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
  if(u.getBoolean("MINER_HASTE"))p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,60,0,true,false));
  if(u.getBoolean("MINER_VEIN"))p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,60,1,true,false));
  if(u.getBoolean("ARCHER_HUNTER")||u.getBoolean("ASSASSIN_SHADOW")||u.getBoolean("MAGE_SPARK"))p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,60,0,true,false));
  if(u.getBoolean("WARRIOR_RAGE"))p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,60,0,true,false));
  if(u.getBoolean("MAGE_WARD")||u.getBoolean("ALCHEMIST_TONIC"))p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,60,0,true,false));
  var attr=p.getAttribute(Attributes.MAX_HEALTH);
  if(attr!=null&&u.getBoolean("WARRIOR_VITALITY")&&attr.getModifier(VITALITY_ID)==null)attr.addPermanentModifier(new AttributeModifier(VITALITY_ID,"SkillTree vitality",4.0,AttributeModifier.Operation.ADDITION));
 }
}