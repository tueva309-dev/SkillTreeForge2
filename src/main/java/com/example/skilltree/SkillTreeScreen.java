package com.example.skilltree;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.Button;
import java.util.ArrayList;
import java.util.List;
public class SkillTreeScreen extends Screen {
 private String message="Выбери класс, чтобы начать путь.";
 public SkillTreeScreen(){super(Component.literal("Древо специализации"));}
 @Override protected void init(){
  if(SkillTreeClientState.classId.isEmpty()){
   int y=height/2-75;for(SkillClass c:SkillClass.values()){final String id=c.name();addRenderableWidget(Button.builder(Component.literal(c.title+" — "+c.description),b->Network.chooseClass(id)).bounds(width/2-135,y,270,24).build();y+=29;}
  }else{
   SkillClass c=SkillClass.byId(SkillTreeClientState.classId);if(c==null)return;
   List<Skill> skills=new ArrayList<>();for(Skill s:Skill.values())if(s.owner==c)skills.add(s);
   int start=width/2-130;for(int i=0;i<skills.size();i++){Skill s=skills.get(i);int index=i;addRenderableWidget(Button.builder(Component.literal((SkillTreeClientState.unlocked.contains(s.name())?"✓ ":"")+s.title+"  •  "+s.cost+" очк."),b->{if(!SkillTreeClientState.unlocked.contains(s.name()))Network.unlock(s.name());}).bounds(start+(i%2)*140,height/2-45+(i/2)*58,130,42).build());}
  }
 }
 @Override public void render(GuiGraphics g,int mx,int my,float partial){
  renderBackground(g);int cx=width/2;
  g.fill(0,0,width,height,0xC909101C);g.fill(cx-175,22,cx+175,height-22,0xF0192436);g.fill(cx-175,22,cx+175,58,0xFF263B59);
  g.drawCenteredString(font,"✦  ДРЕВО СПЕЦИАЛИЗАЦИИ  ✦",cx,36,0xFFFFD477);
  if(SkillTreeClientState.classId.isEmpty()){g.drawCenteredString(font,"ВЫБОР КЛАССА",cx,75,0xFFFFFFFF);g.drawCenteredString(font,"Класс определяет доступную ветку навыков.",cx,95,0xFFB8C8DE);}
  else{SkillClass c=SkillClass.byId(SkillTreeClientState.classId);g.drawCenteredString(font,c==null?"":c.title.toUpperCase(),cx,70,0xFFFFD477);g.drawCenteredString(font,"Очки развития: "+SkillTreeClientState.points,cx,88,0xFF8FE0B2);g.drawCenteredString(font,"1 очко за каждые 5 побед над враждебными мобами",cx,height-42,0xFFB8C8DE);}
  super.render(g,mx,my,partial);
 }
 @Override public boolean isPauseScreen(){return false;}
}