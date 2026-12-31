package com.example.skilltree;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import java.util.UUID;

public class SkillEffects {
    private static final UUID VITALITY_ID = UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112");
    @SubscribeEvent
    public void playerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
        var p=event.player;
        var tree=p.getPersistentData().getCompound("skilltree");
        if (tree.getBoolean("MINING")) p.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 60, 0, true, false));
        if (tree.getBoolean("ARCHERY")) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0, true, false));
        var attr=p.getAttribute(Attributes.MAX_HEALTH);
        if (attr!=null && tree.getBoolean("VITALITY") && attr.getModifier(VITALITY_ID)==null)
            attr.addPermanentModifier(new AttributeModifier(VITALITY_ID, "Skill Tree vitality", 4.0, AttributeModifier.Operation.ADDITION));
    }
}
