package com.example.skilltree;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import net.minecraft.server.level.ServerPlayer;
import java.util.function.Supplier;

public class Network {
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(SkillTreeMod.MODID, "main"), () -> VERSION, VERSION::equals, VERSION::equals);
    private static int id=0;
    public static void register() {
        CHANNEL.messageBuilder(UnlockPacket.class, id++, net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER)
            .encoder((p,b)->b.writeUtf(p.skill)).decoder(b->new UnlockPacket(b.readUtf()))
            .consumerMainThread(UnlockPacket::handle).add();
    }
    public static void unlock(String skill) { CHANNEL.sendToServer(new UnlockPacket(skill)); }

    public static class UnlockPacket {
        final String skill;
        UnlockPacket(String skill) { this.skill=skill; }
        void handle(Supplier<NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> {
                ServerPlayer player=ctx.get().getSender();
                if (player==null) return;
                Skill.byId(skill).ifPresent(s -> {
                    var data=player.getPersistentData();
                    var tree=data.getCompound("skilltree");
                    if (tree.getBoolean(s.name())) return;
                    if (s.prerequisite!=null && !tree.getBoolean(s.prerequisite.name())) return;
                    if (player.experienceLevel < s.cost) return;
                    player.giveExperienceLevels(-s.cost);
                    tree.putBoolean(s.name(), true);
                    data.put("skilltree", tree);
                });
            });
            ctx.get().setPacketHandled(true);
        }
    }
}
