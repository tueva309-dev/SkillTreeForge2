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
    }
}
