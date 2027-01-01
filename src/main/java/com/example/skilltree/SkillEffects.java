package com.example.skilltree;

import java.util.UUID;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class SkillEffects {
    private static final UUID VITALITY_ID = UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112");
    private static final int REFRESH_INTERVAL = 40;
    private static final int EFFECT_DURATION = 85;

    @SubscribeEvent
    public void playerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;
        var player = event.player;
        if (player.tickCount % REFRESH_INTERVAL != 0) return;

        var data = player.getPersistentData().getCompound("skilltree");
        var unlocked = data.getCompound("unlocked");

        // Permanent passive skill bonuses. Amplifier 1 means level II in Minecraft.
        if (unlocked.getBoolean("MINER_HASTE")) apply(player, MobEffects.DIG_SPEED, 0);
        if (unlocked.getBoolean("MINER_VEIN")) apply(player, MobEffects.DIG_SPEED, 1);
        if (unlocked.getBoolean("MINER_LANTERN")) apply(player, MobEffects.NIGHT_VISION, 0);
        if (unlocked.getBoolean("MINER_ENDURANCE") || unlocked.getBoolean("MINER_STONE_SKIN")
                || unlocked.getBoolean("WARRIOR_SHIELD") || unlocked.getBoolean("MAGE_WARD")
                || unlocked.getBoolean("ALCHEMIST_TONIC") || unlocked.getBoolean("ALCHEMIST_PURIFY")) {
            apply(player, MobEffects.DAMAGE_RESISTANCE, unlocked.getBoolean("MINER_STONE_SKIN") ? 1 : 0);
        }
        if (unlocked.getBoolean("WARRIOR_RAGE") || unlocked.getBoolean("ARCHER_PIERCE")
                || unlocked.getBoolean("ARCHER_FOCUS") || unlocked.getBoolean("ASSASSIN_POISON")
                || unlocked.getBoolean("ASSASSIN_EXECUTE") || unlocked.getBoolean("ALCHEMIST_CATALYST")
                || unlocked.getBoolean("MAGE_OVERLOAD")) {
            apply(player, MobEffects.DAMAGE_BOOST, unlocked.getBoolean("MAGE_OVERLOAD") ? 1 : 0);
        }
        if (unlocked.getBoolean("WARRIOR_REGEN") || unlocked.getBoolean("ALCHEMIST_HEAL")) {
            apply(player, MobEffects.REGENERATION, 0);
        }
        if (unlocked.getBoolean("WARRIOR_CHARGE") || unlocked.getBoolean("MAGE_SPARK")
                || unlocked.getBoolean("MAGE_MANA") || unlocked.getBoolean("ARCHER_HUNTER")
                || unlocked.getBoolean("ARCHER_QUIVER") || unlocked.getBoolean("ARCHER_TRACKER")
                || unlocked.getBoolean("ASSASSIN_SHADOW") || unlocked.getBoolean("ASSASSIN_REFLEX")
                || unlocked.getBoolean("ALCHEMIST_BREW")) {
            apply(player, MobEffects.MOVEMENT_SPEED, 0);
        }
        if (unlocked.getBoolean("ASSASSIN_VANISH")) apply(player, MobEffects.INVISIBILITY, 0);

        if (unlocked.getBoolean("WARRIOR_VITALITY")) {
            var attribute = player.getAttribute(Attributes.MAX_HEALTH);
            if (attribute != null && attribute.getModifier(VITALITY_ID) == null) {
                attribute.addPermanentModifier(new AttributeModifier(
                    VITALITY_ID, "SkillTree vitality", 4.0, AttributeModifier.Operation.ADDITION
                ));
            }
        }

        // Every subclass has its own recognizable passive identity.
        switch (data.getString("subclass")) {
            case "WARRIOR_GUARDIAN" -> {
                apply(player, MobEffects.DAMAGE_RESISTANCE, 1);
                apply(player, MobEffects.MOVEMENT_SLOWDOWN, 0);
            }
            case "WARRIOR_BERSERKER" -> {
                apply(player, MobEffects.DAMAGE_BOOST, 1);
                apply(player, MobEffects.MOVEMENT_SPEED, 0);
            }
            case "MAGE_ELEMENTALIST" -> {
                apply(player, MobEffects.DAMAGE_BOOST, 1);
                apply(player, MobEffects.FIRE_RESISTANCE, 0);
            }
            case "MAGE_ARCANIST" -> {
                apply(player, MobEffects.DIG_SPEED, 1);
                apply(player, MobEffects.DAMAGE_RESISTANCE, 0);
            }
            case "ARCHER_SNIPER" -> {
                apply(player, MobEffects.DAMAGE_BOOST, 1);
                apply(player, MobEffects.NIGHT_VISION, 0);
            }
            case "ARCHER_RANGER" -> {
                apply(player, MobEffects.MOVEMENT_SPEED, 1);
                apply(player, MobEffects.JUMP, 0);
            }
            case "ASSASSIN_DUELIST" -> {
                apply(player, MobEffects.DAMAGE_BOOST, 1);
                apply(player, MobEffects.MOVEMENT_SPEED, 1);
            }
            case "ASSASSIN_PHANTOM" -> {
                apply(player, MobEffects.INVISIBILITY, 0);
                apply(player, MobEffects.MOVEMENT_SPEED, 1);
            }
            case "MINER_GEOLOGIST" -> {
                apply(player, MobEffects.DIG_SPEED, 1);
                apply(player, MobEffects.LUCK, 0);
            }
            case "MINER_DEEP_DELVER" -> {
                apply(player, MobEffects.NIGHT_VISION, 0);
                apply(player, MobEffects.DAMAGE_RESISTANCE, 1);
            }
            case "ALCHEMIST_MEDIC" -> {
                apply(player, MobEffects.REGENERATION, 1);
                apply(player, MobEffects.DAMAGE_RESISTANCE, 0);
            }
            case "ALCHEMIST_TRANSMUTER" -> {
                apply(player, MobEffects.DAMAGE_BOOST, 1);
                apply(player, MobEffects.REGENERATION, 0);
            }
            default -> { }
        }
    }

    private static void apply(net.minecraft.world.entity.player.Player player,
                              net.minecraft.world.effect.MobEffect effect, int amplifier) {
        player.addEffect(new MobEffectInstance(effect, EFFECT_DURATION, amplifier, true, false));
    }
}