package com.example.skilltree;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SkillTreeMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SkillSyncEvents {
    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        var oldTree = event.getOriginal().getPersistentData().getCompound("skilltree");
        event.getEntity().getPersistentData().put("skilltree", oldTree.copy());
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) Network.sync(player);
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) Network.sync(player);
    }

    @SubscribeEvent
    public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) Network.sync(player);
    }
}
