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
  CHANNEL.messageBuilder(UseAbilityPacket.class,id++,net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER).encoder((p,b)->b.writeUtf(p.skill)).decoder(b->new UseAbilityPacket(b.readUtf())).consumerMainThread(UseAbilityPacket::handle).add();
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
  ItemStack[] armor=switch(classId){
   case "WARRIOR" -> new ItemStack[]{new ItemStack(ModItems.WARRIOR_HELMET.get()),new ItemStack(ModItems.WARRIOR_CHESTPLATE.get()),new ItemStack(ModItems.WARRIOR_LEGGINGS.get()),new ItemStack(ModItems.WARRIOR_BOOTS.get())};
   case "MAGE" -> new ItemStack[]{new ItemStack(ModItems.MAGE_HOOD.get()),new ItemStack(ModItems.MAGE_ROBE.get()),new ItemStack(ModItems.MAGE_LEGGINGS.get()),new ItemStack(ModItems.MAGE_BOOTS.get())};
   case "ARCHER" -> new ItemStack[]{new ItemStack(ModItems.ARCHER_HOOD.get()),new ItemStack(ModItems.ARCHER_TUNIC.get()),new ItemStack(ModItems.ARCHER_LEGGINGS.get()),new ItemStack(ModItems.ARCHER_BOOTS.get())};
   case "ASSASSIN" -> new ItemStack[]{new ItemStack(ModItems.ASSASSIN_MASK.get()),new ItemStack(ModItems.ASSASSIN_CHESTPLATE.get()),new ItemStack(ModItems.ASSASSIN_LEGGINGS.get()),new ItemStack(ModItems.ASSASSIN_BOOTS.get())};
   case "MINER" -> new ItemStack[]{new ItemStack(ModItems.MINER_HELMET.get()),new ItemStack(ModItems.MINER_CHESTPLATE.get()),new ItemStack(ModItems.MINER_LEGGINGS.get()),new ItemStack(ModItems.MINER_BOOTS.get())};
   case "ALCHEMIST" -> new ItemStack[]{new ItemStack(ModItems.ALCHEMIST_GOGGLES.get()),new ItemStack(ModItems.ALCHEMIST_COAT.get()),new ItemStack(ModItems.ALCHEMIST_LEGGINGS.get()),new ItemStack(ModItems.ALCHEMIST_BOOTS.get())};
   default -> new ItemStack[0];
  };
  for(int i=0;i<armor.length;i++){if(!p.getInventory().add(armor[i]))p.drop(armor[i],false);}
 }
 public static void sync(ServerPlayer p){init(p);var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");CHANNEL.send(PacketDistributor.PLAYER.with(()->p),new StatePacket(t.getString("class"),t.getString("subclass"),t.getInt("points"),u.getAllKeys().toArray(new String[0]),t.getBoolean("abilities_enabled")));}
 public static void chooseClass(String c){CHANNEL.sendToServer(new ChooseClassPacket(c));}
 public static void chooseSubclass(String s){CHANNEL.sendToServer(new ChooseSubclassPacket(s));}
 public static void unlock(String s){CHANNEL.sendToServer(new UnlockPacket(s));}
 public static void toggleAbilities(){CHANNEL.sendToServer(new ToggleAbilitiesPacket());}
 public static void useAbility(String skill){CHANNEL.sendToServer(new UseAbilityPacket(skill));}
 public static void requestAdmin(){CHANNEL.sendToServer(new RequestAdminPacket());}
 public static void adminGrant(String t,int n){CHANNEL.sendToServer(new AdminActionPacket("grant",t,n,""));}
 public static void adminClass(String t,String c){CHANNEL.sendToServer(new AdminActionPacket("class",t,0,c));}
 public static class ChooseClassPacket{final String classId;ChooseClassPacket(String c){classId=c;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");SkillClass c=SkillClass.byId(classId);if(c!=null&&t.getString("class").isEmpty()){t.putString("class",c.name());t.putString("subclass","");t.putInt("points",3);t.putBoolean("abilities_enabled",true);p.getPersistentData().put("skilltree",t);giveClassWeapon(p,c.name());sync(p);}});x.get().setPacketHandled(true);}}
 public static class ChooseSubclassPacket{final String subclassId;ChooseSubclassPacket(String s){subclassId=s;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");SkillSubclass sub=SkillSubclass.byId(subclassId);if(sub!=null&&t.getString("class").equals(sub.owner.name())&&t.getString("subclass").isEmpty()){t.putString("subclass",sub.name());p.getPersistentData().put("skilltree",t);sync(p);}});x.get().setPacketHandled(true);}}
 public static class UnlockPacket{final String skill;UnlockPacket(String s){skill=s;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);Skill.byId(skill).ifPresent(s->{var t=p.getPersistentData().getCompound("skilltree");var u=t.getCompound("unlocked");if(!t.getString("class").equals(s.owner.name())||t.getString("subclass").isEmpty()||u.getBoolean(s.name())||(s.prerequisite!=null&&!u.getBoolean(s.prerequisite.name()))||t.getInt("points")<s.cost)return;t.putInt("points",t.getInt("points")-s.cost);u.putBoolean(s.name(),true);t.put("unlocked",u);p.getPersistentData().put("skilltree",t);sync(p);});});x.get().setPacketHandled(true);}}
 public static class ToggleAbilitiesPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p==null)return;init(p);var t=p.getPersistentData().getCompound("skilltree");if(t.getString("class").isEmpty())return;t.putBoolean("abilities_enabled",!t.getBoolean("abilities_enabled"));if(!t.getBoolean("abilities_enabled")){for(var effect:java.util.List.of(net.minecraft.world.effect.MobEffects.INVISIBILITY,net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,net.minecraft.world.effect.MobEffects.DAMAGE_BOOST,net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,net.minecraft.world.effect.MobEffects.DIG_SPEED,net.minecraft.world.effect.MobEffects.NIGHT_VISION,net.minecraft.world.effect.MobEffects.REGENERATION,net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE,net.minecraft.world.effect.MobEffects.JUMP,net.minecraft.world.effect.MobEffects.LUCK))p.removeEffect(effect);var hp=p.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);if(hp!=null&&hp.getModifier(java.util.UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112"))!=null)hp.removeModifier(java.util.UUID.fromString("6d9d4db0-5ef0-4bdb-ae83-2f63ab16b112"));}p.getPersistentData().put("skilltree",t);p.sendSystemMessage(Component.literal("Способности: "+(t.getBoolean("abilities_enabled")?"включены":"выключены")));sync(p);});x.get().setPacketHandled(true);}}
 public static class AdminActionPacket{final String action,target,classId;final int amount;AdminActionPacket(String a,String t,int n,String c){action=a;target=t;amount=n;classId=c;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer admin=x.get().getSender();if(admin==null||!admin.hasPermissions(2))return;ServerPlayer p=admin.server.getPlayerList().getPlayerByName(target);if(p==null){admin.sendSystemMessage(Component.literal("Игрок не найден или не в сети."));return;}init(p);var t=p.getPersistentData().getCompound("skilltree");if(action.equals("grant"))t.putInt("points",Math.max(0,Math.min(100000,t.getInt("points")+amount)));else if(action.equals("class")){SkillClass c=SkillClass.byId(classId);if(c!=null){t.putString("class",c.name());t.putString("subclass","");t.put("unlocked",new net.minecraft.nbt.CompoundTag());t.putBoolean("abilities_enabled",true);giveClassWeapon(p,c.name());}}p.getPersistentData().put("skilltree",t);sync(p);admin.sendSystemMessage(Component.literal("Данные SkillTree обновлены для "+target));});x.get().setPacketHandled(true);}}

 public static class UseAbilityPacket {
  final String skill; UseAbilityPacket(String s){skill=s;}
  void handle(Supplier<NetworkEvent.Context> x){x.get().enqueueWork(()->{
   ServerPlayer p=x.get().getSender(); if(p==null)return; init(p);
   var data=p.getPersistentData().getCompound("skilltree"); var unlocked=data.getCompound("unlocked");
   Skill ability=Skill.byId(skill).orElse(null);
   if(ability==null||!ability.isActive()||!unlocked.getBoolean(skill)||!data.getString("class").equals(ability.owner.name())||!data.getBoolean("abilities_enabled"))return;
   long now=p.level().getGameTime(); String key="skilltree_cd_"+skill; long ready=data.getLong(key);
   if(now<ready){p.sendSystemMessage(Component.literal("Способность перезаряжается: "+((ready-now+19)/20)+" сек."));return;}
   int cooldown=useAbilityServer(p,skill);
   if(cooldown>0){data.putLong(key,now+cooldown*20L);p.getPersistentData().put("skilltree",data);}
  });x.get().setPacketHandled(true);}
 }
 private static net.minecraft.world.entity.Mob aimedMob(ServerPlayer p,double range){
  var start=p.getEyePosition(); var direction=p.getLookAngle(); var end=start.add(direction.scale(range));
  var hit=net.minecraft.world.entity.projectile.ProjectileUtil.getEntityHitResult(p,start,end,
   p.getBoundingBox().expandTowards(direction.scale(range)).inflate(1.0),
   e->e.isPickable()&&e instanceof net.minecraft.world.entity.Mob,range*range);
  return hit!=null&&hit.getEntity() instanceof net.minecraft.world.entity.Mob mob?mob:null;
 }
 private static int useAbilityServer(ServerPlayer p,String skill){
  var level=p.serverLevel(); var mobs=level.getEntitiesOfClass(net.minecraft.world.entity.Mob.class,p.getBoundingBox().inflate(5),m->m.isAlive());
  switch(skill){
   case "WARRIOR_EXECUTION" -> {var target=aimedMob(p,6);if(target==null){p.sendSystemMessage(Component.literal("Нет моба в прицеле (6 блоков)."));return 0;}
    if(target.getType()==net.minecraft.world.entity.EntityType.WITHER||target.getType()==net.minecraft.world.entity.EntityType.ENDER_DRAGON||target.getType()==net.minecraft.world.entity.EntityType.WARDEN||target.getMaxHealth()>80){p.sendSystemMessage(Component.literal("Эту цель нельзя казнить."));return 0;}
    target.hurt(p.damageSources().playerAttack(p),target.getMaxHealth()+100);p.sendSystemMessage(Component.literal("Казнь!"));return 30;}
   case "WARRIOR_BULWARK" -> {p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,100,1));return 35;}
   case "WARRIOR_WARCRY" -> {for(var e:level.getEntitiesOfClass(net.minecraft.world.entity.player.Player.class,p.getBoundingBox().inflate(8))) {if(e!=p&&!p.isAlliedTo(e))continue;e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST,160,0));e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,160,0));}return 45;}
   case "MAGE_ARCANE_BOLT" -> {var target=aimedMob(p,18);if(target==null){p.sendSystemMessage(Component.literal("Нет цели в прицеле."));return 0;}target.hurt(p.damageSources().magic(),14);target.setSecondsOnFire(3);return 12;}
   case "MAGE_FROST_NOVA" -> {for(var m:mobs){m.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN,100,3));m.hurt(p.damageSources().magic(),5);}return 30;}
   case "MAGE_BLINK" -> {var d=p.getLookAngle().normalize();double x=p.getX()+d.x*5,z=p.getZ()+d.z*5;double y=p.getY();var pos=new net.minecraft.core.BlockPos((int)Math.floor(x),(int)Math.floor(y),(int)Math.floor(z));if(level.getBlockState(pos).isAir()&&level.getBlockState(pos.above()).isAir()){p.teleportTo(x,y,z);p.fallDistance=0;return 12;}p.sendSystemMessage(Component.literal("Путь для скачка заблокирован."));return 0;}
   case "ARCHER_MARKSMAN" -> {var target=aimedMob(p,24);if(target==null){p.sendSystemMessage(Component.literal("Нет цели в прицеле."));return 0;}target.hurt(p.damageSources().playerAttack(p),18);return 18;}
   case "ARCHER_VOLLEY" -> {int hits=0;for(var m:mobs){var delta=m.position().subtract(p.position()).normalize();if(p.getLookAngle().dot(delta)>0.55){m.hurt(p.damageSources().playerAttack(p),7);hits++;}}p.sendSystemMessage(Component.literal("Залп: целей поражено "+hits));return 25;}
   case "ARCHER_EVADE" -> {var d=p.getLookAngle().scale(-1);p.setDeltaMovement(d.x*1.1,0.35,d.z*1.1);p.hurtMarked=true;p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.SLOW_FALLING,80,0));return 18;}
   case "ASSASSIN_SHADOWSTEP" -> {var target=aimedMob(p,8);if(target==null){p.sendSystemMessage(Component.literal("Нет цели в прицеле."));return 0;}var d=target.getLookAngle().scale(-1);p.teleportTo(target.getX()+d.x*1.5,target.getY(),target.getZ()+d.z*1.5);target.hurt(p.damageSources().playerAttack(p),12);return 20;}
   case "ASSASSIN_SMOKE" -> {p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.INVISIBILITY,120,0));p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,120,1));return 35;}
   case "ASSASSIN_MARK" -> {var target=aimedMob(p,12);if(target==null){p.sendSystemMessage(Component.literal("Нет цели в прицеле."));return 0;}target.getPersistentData().putLong("skilltree_marked_until",level.getGameTime()+200);p.sendSystemMessage(Component.literal("Цель помечена на 10 секунд."));return 18;}
   case "MINER_SEISMIC" -> {for(var m:mobs){m.hurt(p.damageSources().playerAttack(p),10);var d=m.position().subtract(p.position()).normalize();m.push(d.x*1.1,0.45,d.z*1.1);}return 25;}
   case "MINER_TUNNEL" -> {p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DIG_SPEED,160,2));p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,160,1));return 30;}
   case "MINER_GUARDIAN" -> {for(var e:level.getEntitiesOfClass(net.minecraft.world.entity.player.Player.class,p.getBoundingBox().inflate(7)))if(e==p||p.isAlliedTo(e))e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE,160,1));return 40;}
   case "ALCHEMIST_RESTORATION" -> {for(var e:level.getEntitiesOfClass(net.minecraft.world.entity.player.Player.class,p.getBoundingBox().inflate(7))){if(e!=p&&!p.isAlliedTo(e))continue;e.heal(8);e.removeEffect(net.minecraft.world.effect.MobEffects.POISON);e.removeEffect(net.minecraft.world.effect.MobEffects.WEAKNESS);}return 35;}
   case "ALCHEMIST_BERSERK_BREW" -> {p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST,200,1));p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED,200,1));return 40;}
   case "ALCHEMIST_CLEANSING" -> {for(var e:level.getEntitiesOfClass(net.minecraft.world.entity.player.Player.class,p.getBoundingBox().inflate(7))){if(e!=p&&!p.isAlliedTo(e))continue;e.removeEffect(net.minecraft.world.effect.MobEffects.POISON);e.removeEffect(net.minecraft.world.effect.MobEffects.WITHER);e.removeEffect(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN);e.removeEffect(net.minecraft.world.effect.MobEffects.WEAKNESS);e.removeEffect(net.minecraft.world.effect.MobEffects.BLINDNESS);}return 30;}
   default -> {return 0;}
  }
 }

 public static class StatePacket{final String classId,subclassId;final int points;final String[] unlocked;final boolean enabled;StatePacket(String c,String sub,int p,String[]u,boolean e){classId=c;subclassId=sub;points=p;unlocked=u;enabled=e;}void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{SkillTreeClientState.set(classId,subclassId,points,unlocked,enabled);net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,()->()->ClientPacketHandler.refreshTree(classId.isEmpty()||subclassId.isEmpty()));});x.get().setPacketHandled(true);}}
 public static class OpenAdminPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->net.minecraftforge.fml.DistExecutor.unsafeRunWhenOn(net.minecraftforge.api.distmarker.Dist.CLIENT,()->()->ClientPacketHandler.openAdmin()));x.get().setPacketHandled(true);}}
 public static class RequestAdminPacket{void handle(Supplier<NetworkEvent.Context>x){x.get().enqueueWork(()->{ServerPlayer p=x.get().getSender();if(p!=null&&p.hasPermissions(2))CHANNEL.send(PacketDistributor.PLAYER.with(()->p),new OpenAdminPacket());});x.get().setPacketHandled(true);}}
}
