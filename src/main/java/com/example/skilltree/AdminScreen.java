package com.example.skilltree;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
public class AdminScreen extends Screen {
 private static String savedTarget="",savedAmount="5";
 private EditBox target,amount;
 public AdminScreen(){super(Component.literal("SkillTree · Управление"));}
 private static Path configPath(){return Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("skilltree-admin.properties");}
 private static void load(){try{Path p=configPath();if(Files.exists(p)){Properties v=new Properties();try(var in=Files.newInputStream(p)){v.load(in);}savedTarget=v.getProperty("player","");savedAmount=v.getProperty("amount","5");}}catch(Exception ignored){}}
 private static void save(String player,String points){savedTarget=player;savedAmount=points;try{Path p=configPath();Files.createDirectories(p.getParent());Properties v=new Properties();v.setProperty("player",player);v.setProperty("amount",points);try(var out=Files.newOutputStream(p)){v.store(out,"SkillTree admin form memory");}}catch(Exception ignored){}}
 @Override protected void init(){
  load();int cx=width/2;
  target=new EditBox(font,cx-125,82,250,22,Component.literal("Игрок"));target.setHint(Component.literal("Ник игрока"));target.setValue(savedTarget);
  amount=new EditBox(font,cx-125,125,250,22,Component.literal("Очки"));amount.setHint(Component.literal("Сколько очков выдать"));amount.setValue(savedAmount);
  addRenderableWidget(target);addRenderableWidget(amount);
  addRenderableWidget(Button.builder(Component.literal("✦  ВЫДАТЬ ОЧКИ"),b->{save(target.getValue().trim(),amount.getValue().trim());try{Network.adminGrant(target.getValue().trim(),Integer.parseInt(amount.getValue().trim()));}catch(NumberFormatException ignored){}}).bounds(cx-125,158,250,25).build());
  int y=205;for(SkillClass c:SkillClass.values()){final String id=c.name();addRenderableWidget(Button.builder(Component.literal("Назначить класс  ·  "+c.title),b->{save(target.getValue().trim(),amount.getValue().trim());Network.adminClass(target.getValue().trim(),id);}).bounds(cx-125,y,250,22).build());y+=27;}
  addRenderableWidget(Button.builder(Component.literal("Закрыть"),b->{save(target.getValue().trim(),amount.getValue().trim());onClose();}).bounds(cx-55,height-42,110,24).build());
 }
 @Override public void render(GuiGraphics g,int mx,int my,float partial){
  g.fillGradient(0,0,width,height,0xF2070D19,0xF21B2940);int cx=width/2;
  g.fill(cx-168,21,cx+168,height-17,0xFF050A13);g.fillGradient(cx-165,24,cx+165,height-20,0xFF1D2D45,0xFF101A2A);g.fillGradient(cx-165,24,cx+165,65,0xFF354E70,0xFF1F304A);g.fill(cx-165,65,cx+165,68,0xFFD8A85C);
  g.drawCenteredString(font,"✦  ПАНЕЛЬ АДМИНИСТРАТОРА  ✦",cx,39,0xFFFFD98A);
  g.drawString(font,"ИГРОК",cx-125,70,0xFFB7C7DC);g.drawString(font,"КОЛИЧЕСТВО ОЧКОВ",cx-125,113,0xFFB7C7DC);
  g.drawCenteredString(font,"Поля сохраняются автоматически на этом ПК",cx,height-58,0xFF8FD9C0);
  super.render(g,mx,my,partial);
 }
 @Override public void onClose(){if(target!=null&&amount!=null)save(target.getValue().trim(),amount.getValue().trim());super.onClose();}
 @Override public boolean isPauseScreen(){return false;}
}