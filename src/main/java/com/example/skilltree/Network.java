package com.example.skilltree;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Network {
    private static final String VERSION = "2";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(SkillTreeMod.MODID, "main"), () -> VERSION, VERSION::equals, VERSION::equals);
    private static int id = 0;

    public static void register() {
        CHANNEL.messageBuilder(UnlockPacket.class, id++, net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER)
            .encoder((p,b) -> b.writeUtf(p.skill)).decoder(b -> new UnlockPacket(b.readUtf(64)))
            .consumerMainThread(UnlockPacket::handle).add();
        CHANNEL.messageBuilder(SyncPacket.class, id++, net.minecraftforge.network.NetworkDirection.PLAY_TO_CLIENT)
            .encoder((p,b) -> b.writeUtf(p.unlocked)).decoder(b -> new SyncPacket(b.readUtf(32767)))
            .consumerMainThread(SyncPacket::handle).add();
    }
    public static void unlock(String skill) { CHANNEL.sendToServer(new UnlockPacket(skill)); }
    public static void sync(ServerPlayer player) {
        var tree = player.getPersistentData().getCompound("skilltree");
        String unlocked = tree.getAllKeys().stream().filter(tree::getBoolean)
            .filter(k -> Skill.byId(k).isPresent()).collect(Collectors.joining(","));
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SyncPacket(unlocked));
    }
    private static class SyncPacket {
        final String unlocked;
        SyncPacket(String unlocked) { this.unlocked=unlocked; }
        void handle(Supplier<NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> SkillProgress.replace(unlocked));
            ctx.get().setPacketHandled(true);
        }
    }
    private static class UnlockPacket {
        final String skill;
        UnlockPacket(String skill) { this.skill=skill; }
        void handle(Supplier<NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> {
                ServerPlayer player=ctx.get().getSender();
                if (player==null) return;
                Skill.byId(skill).ifPresent(s -> {
                    var tree=player.getPersistentData().getCompound("skilltree");
                    if (tree.getBoolean(s.name())) { sync(player); return; }
                    if (s.prerequisite!=null && !tree.getBoolean(s.prerequisite.name())) { sync(player); return; }
                    if (player.experienceLevel<s.cost) { sync(player); return; }
                    player.giveExperienceLevels(-s.cost);
                    tree.putBoolean(s.name(), true);
                    player.getPersistentData().put("skilltree", tree);
                    sync(player);
                });
            });
            ctx.get().setPacketHandled(true);
        }
    }
}
