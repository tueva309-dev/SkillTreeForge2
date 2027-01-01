package com.example.skilltree;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class AdminScreen extends Screen {
 private EditBox target,amount;
 public AdminScreen(){super(Component.literal("SkillTree Admin"));}
 @Override protected void init(){
  int cx=width/2;
  target=new EditBox(font,cx-110,65,220,20,Component.literal("Игрок"));target.setHint(Component.literal("Ник игрока"));
  amount=new EditBox(font,cx-110,105,220,20,Component.literal("Поинты"));amount.setHint(Component.literal("Количество очков"));amount.setValue("5");
  addRenderableWidget(target);addRenderableWidget(amount);
  addRenderableWidget(Button.builder(Component.literal("Выдать очки"),b->{try{Network.adminGrant(target.getValue().trim(),Integer.parseInt(amount.getValue().trim()));}catch(NumberFormatException ignored){}}).bounds(cx-110,135,220,20).build());
  int y=175;
  for(SkillClass c:SkillClass.values()){
   final String classId=c.name();
   addRenderableWidget(Button.builder(Component.literal("Сменить класс: "+c.title),b->Network.adminClass(target.getValue().trim(),classId)).bounds(cx-110,y,220,20).build());
   y+=24;
  }
  addRenderableWidget(Button.builder(Component.literal("Закрыть"),b->onClose()).bounds(cx-50,height-30,100,20).build());
 }
 @Override public void render(GuiGraphics g,int mx,int my,float partial){renderBackground(g);g.fill(width/2-145,35,width/2+145,height-15,0xF0182030);g.drawCenteredString(font,"АДМИН-ПАНЕЛЬ SKILLTREE",width/2,45,0xFFFFD36A);g.drawString(font,"Игрок:",width/2-110,53,0xFFFFFFFF);g.drawString(font,"Количество:",width/2-110,93,0xFFFFFFFF);super.render(g,mx,my,partial);}
 @Override public boolean isPauseScreen(){return false;}
}