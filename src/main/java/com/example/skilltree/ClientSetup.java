package com.example.skilltree;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;

@EventBusSubscriber(modid=SkillTreeMod.MODID, bus=EventBusSubscriber.Bus.MOD, value=Dist.CLIENT)
public class ClientSetup {
    public static KeyMapping OPEN;
    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        OPEN = new KeyMapping("key.skilltree.open", KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K, "key.categories.skilltree");
        event.register(OPEN);
        MinecraftForge.EVENT_BUS.register(ClientSetup.class);
    }
    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase==TickEvent.Phase.END && OPEN!=null && OPEN.consumeClick() && Minecraft.getInstance().player!=null)
            Minecraft.getInstance().setScreen(new SkillTreeScreen());
    }
}
