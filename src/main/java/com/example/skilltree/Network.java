package com.example.skilltree;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import java.util.function.Supplier;

public class Network {
 private static final String VERSION="4";
 public static final SimpleChannel CHANNEL=NetworkRegistry.newSimpleChannel(new ResourceLocation(SkillTreeMod.MODID,"main"),()->VERSION,VERSION::equals,VERSION::equals);
 private static int id=0;
 public static void register(){
  CHANNEL.messageBuilder(ChooseClassPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->b.writeUtf(p.classId)).decoder(b->new ChooseClassPacket(b.readUtf())).consumerMainThread(ChooseClassPacket::handle).add();
  CHANNEL.messageBuilder(ChooseSubclassPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->b.writeUtf(p.subclassId)).decoder(b->new ChooseSubclassPacket(b.readUtf())).consumerMainThread(ChooseSubclassPacket::handle).add();
  CHANNEL.messageBuilder(UnlockPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->b.writeUtf(p.skill)).decoder(b->new UnlockPacket(b.readUtf())).consumerMainThread(UnlockPacket::handle).add();
  CHANNEL.messageBuilder(AdminActionPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->{b.writeUtf(p.action);b.writeUtf(p.target);b.writeVarInt(p.amount);b.writeUtf(p.classId);}).decoder(b->new AdminActionPacket(b.readUtf(),b.readUtf(),b.readVarInt(),b.readUtf())).consumerMainThread(AdminActionPacket::handle).add();
  CHANNEL.messageBuilder(StatePacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_CLIENT).encoder((p,b)->{b.writeUtf(p.classId);b.writeUtf(p.subclassId);b.writeVarInt(p.points);b.writeBoolean(p.enabled);b.writeVarInt(p.unlocked.length);for(String s:p.unlocked)b.writeUtf(s);}).decoder(b->{String c=b.readUtf();String sub=b.readUtf();int points=b.readVarInt();boolean enabled=b.readBoolean();int n=b.readVarInt();String[] u=new String[n];for(int i=0;i<n;i++)u[i]=b.readUtf();return new StatePacket(c,sub,points,u,enabled);}).consumerMainThread(StatePacket::handle).add();
  CHANNEL.messageBuilder(OpenAdminPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_CLIENT).encoder((p,b)->{}).decoder(b->new OpenAdminPacket()).consumerMainThread(OpenAdminPacket::handle).add();
  CHANNEL.messageBuilder(RequestAdminPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->{}).decoder(b->new RequestAdminPacket()).consumerMainThread(RequestAdminPacket::handle).add();
  CHANNEL.messageBuilder(ToggleAbilitiesPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->{}).decoder(b->new ToggleAbilitiesPacket()).consumerMainThread(ToggleAbilitiesPacket::handle).add();
 }
 private static void init(ServerPlayer p){
  var root=p.getPersistentData();var t=root.getCompound("skilltree");
  if(!root.contains("skilltree")){t.putString("class","");t.putString("subclass","");t.putInt("points",0);t.putInt("kills",0);t.put("unlocked",new net.minecraft.nbt.CompoundTag());}
  if(!t.contains("abilities_enabled"))t.putBoolean("abilities_enabled",true);
  root.put("skilltree",t);
 }
 private static void giveClassWeapon(ServerPlayer p,String classId){
  ItemStack stack=switch(classId){
   case "ASSASSIN" -> new ItemStack(ModItems.ASSASSIN_BLADE.get());
   case "WARRIOR" -> new ItemStack(ModItems.WARRIOR_GREATSWORD.get());
   case "MAGE" -> new ItemStack(ModItems.MAGE_FOCUS.get());
   case "ARCHER" -> new ItemStack(ModItems.RANGER_BOW.get());
   case "MINER" -> new ItemStack(ModItems.MINER_PICKAXE.get());
   case "ALCHEMIST" -> new ItemStack(ModItems.ALCHEMIST_CATALYST.get());
   default -> ItemStack.EMPTY;
  };
  if(!stack.isEmpty()&&!p.getInventory().add(stack))p.drop(stack,false);
 }
 public static void sync(ServerPlayer p){init(p);var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");CHANNEL.send(PacketDistributor.PLAYER.with(()->p),new StatePacket(t.getString("class"),t.getString("subclass"),t.getInt("points"),u.getAllKeys().toArray(new String[0]),t.getBoolean("abilities_enabled")));}
 public static void chooseClass(String c){CHANNEL.sendToServer(new ChooseClassPacket(c));}
 public static void chooseSubclass(String s){CHANNEL.sendToServer(new ChooseSubclassPacket(s));}
 public static void unlock(String s){CHANNEL.sendToServer(new UnlockPacket(s));}
 public static void toggleAbilities(){CHANNEL.sendToServer(new ToggleAbilitiesPacket());}
 public static void requestAdmin(){CHANNEL.sendToServer(new RequestAdminPacket());}
 public static void adminGrant(String t,int n){CHANNEL.sendToServer(new AdminActionPacket("grant",t,n,""));}
 public static void adminClass(String t,String c){CHANNEL.sendToServer(new AdminActionPacket("class",t,0,c));}
 public static class ChooseClassPacket{final String classId;ChooseClassPacket(String c){classId=c;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");SkillClass c=SkillClass.byId(classId);if(c!=null&&t.getString("class").isEmpty()){t.putString("class",c.name());t.putString("subclass","");t.putInt("points",3);t.putBoolean("abilities_enabled",true);p.getPersistentData().put("skilltree",t);giveClassWeapon(p,c.name());sync(p);}});x.get().setPacketHandled(true);}}
 public static class ChooseSubclassPacket{final String subclassId;ChooseSubclassPacket(String s){subclassId=s;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");SkillSubclass sub=SkillSubclass.byId(subclassId);if(sub!=null&&t.getString("class").equals(sub.owner.name())&&t.getString("subclass").isEmpty()){t.putString("subclass",sub.name());p.getPersistentData().put("skilltree",t);sync(p);}});x.get().setPacketHandled(true);}}
 public static class UnlockPacket{final String skill;UnlockPacket(String s){skill=s;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);Skill.byId(skill).ifPresent(s->{var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");if(!t.getString("class").equals(s.owner.name())||t.getString("subclass").isEmpty()||u.getBoolean(s.name())||(s.prerequisite!=null&&!u.getBoolean(s.prerequisite.name()))||t.getInt("points")<s.cost)return;t.putInt("points",t.getInt("points")-s.cost);u.putBoolean(s.name(),true);t.put("unlocked",u);p.getPersistentData().put("skilltree",t);sync(p);});});x.get().setPacketHandled(true);}}
 public static class ToggleAbilitiesPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");if(t.getString("class").isEmpty())return;t.putBoolean("abilities_enabled",!t.getBoolean("abilities_enabled"));if(!t.getBoolean("abilities_enabled")){for(var effect:java.util.List.of(net.minecraft.world.effect.MobEffects.INVISIBILITY,net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,net.minecraft.world.effect.MobEffects.DAMAGE_BOOST,net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,net.minecraft.world.effect.MobEffects.DIG_SPEED,net.minecraft.world.effect.MobEffects.NIGHT_VISION,net.minecraft.world.effect.MobEffects.REGENERATION,net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE,net.minecraft.world.effect.MobEffects.JUMP,net.minecraft.world.effect.MobEffects.LUCK))p.removeEffect(effect);var hp=p.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);if(hp!=null&&hp.getModifier(java.util.UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112"))!=null)hp.removeModifier(java.util.UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112"));}p.getPersistentData().put("skilltree",t);p.sendSystemMessage(Component.literal("Способности: "+(t.getBoolean("abilities_enabled")?"включены":"выключены")));sync(p);});x.get().setPacketHandled(true);}}
 public static class AdminActionPacket{final String action,target,classId;final int amount;AdminActionPacket(String a,String t,int n,String c){action=a;target=t;amount=n;classId=c;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer admin=x.get().getSender();if(admin==null||!admin.hasPermissions(2))return;ServerPlayer p=admin.server.getPlayerList().getPlayerByName(target);if(p==null){admin.sendSystemMessage(Component.literal("Игрок не найден или не в сети."));return;}init(p);var t=p.getPersistentData().getCompound("skilltree");if(action.equals("grant"))t.putInt("points",Math.max(0,Math.min(100000,t.getInt("points")+amount)));else if(action.equals("class")){SkillClass c=SkillClass.byId(classId);if(c!=null){t.putString("class",c.name());t.putString("subclass","");t.put("unlocked",new net.minecraft.nbt.CompoundTag());t.putBoolean("abilities_enabled",true);giveClassWeapon(p,c.name());}}p.getPersistentData().put("skilltree",t);sync(p);admin.sendSystemMessage(Component.literal("Данные SkillTree обновлены для "+target));});x.get().setPacketHandled(true);}}
 public static class StatePacket{final String classId,subclassId;final int points;final String[] unlocked;final boolean enabled;StatePacket(String c,String sub,int p,String[]u,boolean e){classId=c;subclassId=sub;points=p;unlocked=u;enabled=e;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{SkillTreeClientState.set(classId,subclassId,points,unlocked,enabled);net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,()->()->ClientPacketHandler.refreshTree(classId.isEmpty()||subclassId.isEmpty()));});x.get().setPacketHandled(true);}}
 public static class OpenAdminPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,()->()->ClientPacketHandler.openAdmin()));x.get().setPacketHandled(true);}}
 public static class RequestAdminPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p!=null&&p.hasPermissions(2))CHANNEL.send(PacketDistributor.PLAYER.with(()->p),new OpenAdminPacket());});x.get().setPacketHandled(true);}}
}
