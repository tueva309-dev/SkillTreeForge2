package com.example.skilltree;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.client.Minecraft;

@Mod.EventBusSubscriber(modid = SkillTreeMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientTickHandler {
    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || Minecraft.getInstance().player == null) return;
        if (ClientSetup.OPEN != null && ClientSetup.OPEN.consumeClick()) {
            Minecraft.getInstance().setScreen(new SkillTreeScreen());
        }
        if (ClientSetup.TOGGLE_ABILITIES != null && ClientSetup.TOGGLE_ABILITIES.consumeClick()) {
            Network.toggleAbilities();
        }
        if (ClientSetup.USE_ABILITY != null && ClientSetup.USE_ABILITY.consumeClick()) {
            String ability = switch (SkillTreeClientState.classId) {
                case "WARRIOR" -> "WARRIOR_EXECUTION";
                case "MAGE" -> "MAGE_ARCANE_BOLT";
                case "ARCHER" -> "ARCHER_MARKSMAN";
                case "ASSASSIN" -> "ASSASSIN_SHADOWSTEP";
                case "MINER" -> "MINER_SEISMIC";
                case "ALCHEMIST" -> "ALCHEMIST_RESTORATION";
                default -> "";
            };
            if (!ability.isEmpty() && SkillTreeClientState.unlocked.contains(ability)) Network.useAbility(ability);
            else if (!ability.isEmpty()) Minecraft.getInstance().player.displayClientMessage(net.minecraft.network.chat.Component.literal("Сначала открой активный навык в древе!"), true);
        }
    }
}
