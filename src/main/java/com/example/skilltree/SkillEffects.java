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
    private static final UUID POWER_ID=UUID.fromString("f22e5e3b-67c4-48b2-bc52-a1b0b37b0d01");

    @SubscribeEvent
    public void playerTick(TickEvent.PlayerTickEvent event) {
        if(event.phase!=TickEvent.Phase.END||event.player.level().isClientSide) return;
        var p=event.player;
        var tree=p.getPersistentData().getCompound("skilltree");

        if(tree.getBoolean("MINER_HASTE")) p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,80,0,true,false));
        if(tree.getBoolean("MINER_VEIN")) p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED,80,1,true,false));
        if(tree.getBoolean("MAGE_MANA")) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,80,0,true,false));
        if(tree.getBoolean("ASSASSIN_STEP")) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,80,1,true,false));
        if(tree.getBoolean("ALCHEMIST_REGEN")) p.addEffect(new MobEffectInstance(MobEffects.REGENERATION,80,0,true,false));
        if(tree.getBoolean("ALCHEMIST_RESIST")) p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,80,0,true,false));
        if(tree.getBoolean("WARRIOR_GUARD")) p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,80,0,true,false));
        if(tree.getBoolean("WARRIOR_FURY")) p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,80,0,true,false));
        if(tree.getBoolean("ARCHER_AIM")) p.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,240,0,true,false));
        if(tree.getBoolean("MAGE_ASCENSION")) p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,80,0,true,false));

        var health=p.getAttribute(Attributes.MAX_HEALTH);
        if(health!=null&&tree.getBoolean("WARRIOR_VITALITY")&&health.getModifier(VITALITY_ID)==null)
            health.addPermanentModifier(new AttributeModifier(VITALITY_ID,"Skill Tree vitality",4.0,AttributeModifier.Operation.ADDITION));
        var damage=p.getAttribute(Attributes.ATTACK_DAMAGE);
        if(damage!=null&&tree.getBoolean("WARRIOR_POWER")&&damage.getModifier(POWER_ID)==null)
            damage.addPermanentModifier(new AttributeModifier(POWER_ID,"Skill Tree power",1.0,AttributeModifier.Operation.ADDITION));
    }
}
