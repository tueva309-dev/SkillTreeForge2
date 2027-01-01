package com.example.skilltree;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import java.util.function.Supplier;
public class Network {
 private static final String VERSION="2";
 public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation(SkillTreeMod.MODID,"main"),()->VERSION,VERSION::equals,VERSION::equals);
 private static int id=0;
 public static void register(){
  CHANNEL.messageBuilder(ChooseClassPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->b.writeUtf(p.classId)).decoder(b->new ChooseClassPacket(b.readUtf())).consumerMainThread(ChooseClassPacket::handle).add();
  CHANNEL.messageBuilder(UnlockPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->b.writeUtf(p.skill)).decoder(b->new UnlockPacket(b.readUtf())).consumerMainThread(UnlockPacket::handle).add();
  CHANNEL.messageBuilder(AdminActionPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->{b.writeUtf(p.action);b.writeUtf(p.target);b.writeVarInt(p.amount);b.writeUtf(p.classId);}).decoder(b->new AdminActionPacket(b.readUtf(),b.readUtf(),b.readVarInt(),b.readUtf())).consumerMainThread(AdminActionPacket::handle).add();
  CHANNEL.messageBuilder(StatePacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_CLIENT).encoder((p,b)->{b.writeUtf(p.classId);b.writeVarInt(p.points);b.writeVarInt(p.unlocked.length);for(String s:p.unlocked)b.writeUtf(s);}).decoder(b->{String c=b.readUtf();int npoints=b.readVarInt();int n=b.readVarInt();String[] u=new String[n];for(int i=0;i<n;i++)u[i]=b.readUtf();return new StatePacket(c,npoints,u);}).consumerMainThread(StatePacket::handle).add();
  CHANNEL.messageBuilder(OpenAdminPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_CLIENT).encoder((p,b)->{}).decoder(b->new OpenAdminPacket()).consumerMainThread(OpenAdminPacket::handle).add();
 }
 private static void init(ServerPlayer p){var root=p.getPersistentData();var t=root.getCompound("skilltree");if(!root.contains("skilltree")){t.putString("class","");t.putInt("points",0);t.putInt("kills",0);t.put("unlocked",new net.minecraft.nbt.CompoundTag());root.put("skilltree",t);}}
 public static void sync(ServerPlayer p){init(p);var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");CHANNEL.send(PacketDistributor.PLAYER.with(()->p),new StatePacket(t.getString("class"),t.getInt("points"),u.getAllKeys().toArray(new String[0])));}
 public static void chooseClass(String c){CHANNEL.sendToServer(new ChooseClassPacket(c));}
 public static void unlock(String s){CHANNEL.sendToServer(new UnlockPacket(s));}
 public static void adminGrant(String t,int n){CHANNEL.sendToServer(new AdminActionPacket("grant",t,n,""));}
 public static void adminClass(String t,String c){CHANNEL.sendToServer(new AdminActionPacket("class",t,0,c));}
 public static class ChooseClassPacket{final String classId;ChooseClassPacket(String c){classId=c;}void handle(Supplier<NetworkEvent.Context> x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");SkillClass c=SkillClass.byId(classId);if(c!=null&&t.getString("class").isEmpty()){t.putString("class",c.name());t.putInt("points",3);p.getPersistentData().put("skilltree",t);sync(p);}});x.get().setPacketHandled(true);}}
 public static class UnlockPacket{final String skill;UnlockPacket(String s){skill=s;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);Skill.byId(skill).ifPresent(s->{var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");if(!t.getString("class").equals(s.owner.name())||u.getBoolean(s.name())||(s.prerequisite!=null&&!u.getBoolean(s.prerequisite.name()))||t.getInt("points")<s.cost)return;t.putInt("points",t.getInt("points")-s.cost);u.putBoolean(s.name(),true);t.put("unlocked",u);p.getPersistentData().put("skilltree",t);sync(p);});});x.get().setPacketHandled(true);}}
 public static class AdminActionPacket{final String action,target,classId;final int amount;AdminActionPacket(String a,String t,int n,String c){action=a;target=t;amount=n;classId=c;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer admin=x.get().getSender();if(admin==null||!admin.hasPermissions(2))return;ServerPlayer p=admin.server.getPlayerList().getPlayerByName(target);if(p==null){admin.sendSystemMessage(net.minecraft.network.chat.Component.literal("Игрок не найден или не в сети."));return;}init(p);var t=p.getPersistentData().getCompound("skilltree");if(action.equals("grant"))t.putInt("points",Math.max(0,Math.min(100000,t.getInt("points")+amount)));else if(action.equals("class")){SkillClass c=SkillClass.byId(classId);if(c!=null){t.putString("class",c.name());t.put("unlocked",new net.minecraft.nbt.CompoundTag());}}p.getPersistentData().put("skilltree",t);sync(p);admin.sendSystemMessage(net.minecraft.network.chat.Component.literal("Данные SkillTree обновлены для "+target));});x.get().setPacketHandled(true);}}
 public static class StatePacket{final String classId;final int points;final String[] unlocked;StatePacket(String c,int p,String[]u){classId=c;points=p;unlocked=u;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->SkillTreeClientState.set(classId,points,unlocked));x.get().setPacketHandled(true);}}
 public static class OpenAdminPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->net.minecraft.client.Minecraft.getInstance().setScreen(new AdminScreen()));x.get().setPacketHandled(true);}}
}