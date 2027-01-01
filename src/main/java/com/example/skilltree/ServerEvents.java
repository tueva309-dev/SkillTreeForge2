package com.example.skilltree;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid=SkillTreeMod.MODID)
public class ServerEvents {
 @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent e){if(e.getEntity() instanceof ServerPlayer p)Network.sync(p);}
 @SubscribeEvent public static void onClone(PlayerEvent.Clone e){
  e.getEntity().getPersistentData().put("skilltree",e.getOriginal().getPersistentData().getCompound("skilltree").copy());
 }

 @SubscribeEvent public static void onMarkedHit(LivingHurtEvent e){
  if(!(e.getSource().getEntity() instanceof ServerPlayer p))return;
  var target=e.getEntity();long until=target.getPersistentData().getLong("skilltree_marked_until");
  if(until>=p.level().getGameTime()&&until>0){e.setAmount(e.getAmount()*1.75F);target.getPersistentData().putLong("skilltree_marked_until",0L);p.sendSystemMessage(net.minecraft.network.chat.Component.literal("Метка смерти сработала!"));}
 }
 @SubscribeEvent public static void onMobKilled(LivingDeathEvent e){
  if(!(e.getSource().getEntity() instanceof ServerPlayer p)||!(e.getEntity() instanceof Monster))return;
  var tag=p.getPersistentData().getCompound("skilltree");if(tag.getString("class").isEmpty())return;
  int kills=tag.getInt("kills")+1;
  if(kills>=5){tag.putInt("kills",0);tag.putInt("points",tag.getInt("points")+1);}else tag.putInt("kills",kills);
  p.getPersistentData().put("skilltree",tag);Network.sync(p);
 }
 @SubscribeEvent public static void commands(RegisterCommandsEvent e){
  e.getDispatcher().register(Commands.literal("skilltree").then(Commands.literal("admin").requires(s->s.hasPermission(2)).executes(c->{
   if(c.getSource().getEntity() instanceof ServerPlayer p)Network.CHANNEL.send(net.minecraftforge.network.PacketDistributor.PLAYER.with(()->p),new Network.OpenAdminPacket());return 1;
  })));
 }
}