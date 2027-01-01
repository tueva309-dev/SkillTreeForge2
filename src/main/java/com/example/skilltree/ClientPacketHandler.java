package com.example.skilltree;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
@OnlyIn(Dist.CLIENT)
public class ClientPacketHandler {
 public static void refreshTree(boolean noClass) {
  Minecraft mc=Minecraft.getInstance();
  if(mc.screen instanceof SkillTreeScreen || (noClass && mc.player!=null && mc.screen==null))
   mc.setScreen(new SkillTreeScreen());
 }
 public static void openAdmin(){Minecraft.getInstance().setScreen(new AdminScreen());}
}