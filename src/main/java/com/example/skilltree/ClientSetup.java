package com.example.skilltree;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = SkillTreeMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    public static KeyMapping OPEN;
    public static KeyMapping TOGGLE_ABILITIES;
    public static KeyMapping USE_ABILITY;

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        OPEN = new KeyMapping("key.skilltree.open", KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K, "key.categories.skilltree");
        TOGGLE_ABILITIES = new KeyMapping("key.skilltree.toggle_abilities", KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, "key.categories.skilltree");
        event.register(OPEN);
        event.register(TOGGLE_ABILITIES);
        USE_ABILITY = new KeyMapping("key.skilltree.use_ability", KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, "key.categories.skilltree");
        event.register(USE_ABILITY);
    }
}
