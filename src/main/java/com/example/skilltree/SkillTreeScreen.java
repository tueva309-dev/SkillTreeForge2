package com.example.skilltree;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.Button;
import java.util.ArrayList;
import java.util.List;
public class SkillTreeScreen extends Screen {
 private final List<Skill> visibleSkills=new ArrayList<>();
 public SkillTreeScreen(){super(Component.literal("Хроники героя"));}
 @Override protected void init(){
  int cx=width/2;
  if(SkillTreeClientState.classId.isEmpty()){
   int y=Math.max(82,height/2-92);
   for(SkillClass c:SkillClass.values()){final String id=c.name();addRenderableWidget(Button.builder(Component.literal(c.title+"  ›"),b->Network.chooseClass(id)).bounds(cx-145,y,290,28).build());y+=34;}
  }else if(SkillTreeClientState.subclassId.isEmpty()){
   SkillClass owner=SkillClass.byId(SkillTreeClientState.classId);if(owner==null)return;int y=Math.max(100,height/2-48);
   for(SkillSubclass sub:SkillSubclass.values())if(sub.owner==owner){final String id=sub.name();addRenderableWidget(Button.builder(Component.literal(sub.title+"  ›"),b->Network.chooseSubclass(id)).bounds(cx-145,y,290,34).build());y+=46;}
  }else{
   SkillClass owner=SkillClass.byId(SkillTreeClientState.classId);if(owner==null)return;visibleSkills.clear();for(Skill s:Skill.values())if(s.owner==owner)visibleSkills.add(s);
   int cardW=126,cardH=76,gap=9,total=cardW*3+gap*2,start=cx-total/2,top=105;
   for(int i=0;i<visibleSkills.size();i++){Skill s=visibleSkills.get(i);int x=start+(i%3)*(cardW+gap),y=top+(i/3)*(cardH+gap);boolean bought=SkillTreeClientState.unlocked.contains(s.name());boolean ready=s.prerequisite==null||SkillTreeClientState.unlocked.contains(s.prerequisite.name());boolean canBuy=bought?s.isActive():ready&&SkillTreeClientState.points>=s.cost;
    addRenderableWidget(Button.builder(Component.literal((bought?(s.isActive()?"⚡ ":"✓ "):"")+s.title+(bought?"":"  ·  "+s.cost+"✦")),b->{if(!SkillTreeClientState.unlocked.contains(s.name()))Network.unlock(s.name());else if(s.isActive())Network.useAbility(s.name());}).bounds(x,y,cardW,cardH).build()).active=canBuy;
   }
  }
  if(!SkillTreeClientState.classId.isEmpty()) {
   addRenderableWidget(Button.builder(Component.literal("Способности: "+(SkillTreeClientState.abilitiesEnabled?"ВКЛ":"ВЫКЛ")),b->Network.toggleAbilities())
    .bounds(width/2+48,68,142,20).build());
  }
  addRenderableWidget(Button.builder(Component.literal("✕"),b->onClose()).bounds(width/2+190,27,22,20).build());
 }
 @Override public void render(GuiGraphics g,int mx,int my,float partial){
  g.fillGradient(0,0,width,height,0xF20A1020,0xF21A2439);
  int cx=width/2,left=cx-210,right=cx+210;
  g.fill(left-3,17,right+3,height-17,0xFF050A13);g.fillGradient(left,20,right,height-20,0xFF1C2C45,0xFF101A2B);g.fill(left-3,17,right+3,19,0xFFD8A85C);g.fill(left-3,height-19,right+3,height-17,0xFF805C35);
  g.fill(left,20,right,62,0xFF263B59);g.fill(left,63,right,65,0xFFB88A49);
  g.drawCenteredString(font,"✦  ХРОНИКИ ГЕРОЯ  ✦",cx,34,0xFFFFD98A);
  if(SkillTreeClientState.classId.isEmpty()){
   g.drawCenteredString(font,"ВЫБЕРИ СВОЙ ПУТЬ",cx,75,0xFFFFFFFF);g.drawCenteredString(font,"Каждый класс открывает уникальную ветку развития",cx,Math.max(82,height/2-108),0xFFB7C7DC);
  }else{
   SkillClass c=SkillClass.byId(SkillTreeClientState.classId);
   if(c!=null){g.drawString(font,c.title.toUpperCase(),left+17,76,0xFFFFD98A);g.drawString(font,c.description,left+17,89,0xFFB7C7DC);}
   if(SkillTreeClientState.subclassId.isEmpty()){
    g.drawCenteredString(font,"ВЫБЕРИ ПОДКЛАСС",cx,Math.max(80,height/2-72),0xFFFFFFFF);
    g.drawCenteredString(font,"Подкласс задаёт стиль игры и специализацию героя",cx,Math.max(92,height/2-58),0xFFB7C7DC);
   }else{
    SkillSubclass sub=SkillSubclass.byId(SkillTreeClientState.subclassId);
    if(sub!=null){g.drawString(font,sub.title+"  ·  "+sub.description,left+17,96,0xFF8FD9C0);}
    g.fill(left+12,height-42,right-12,height-27,0xFF253A51);
    g.drawString(font,"✦ "+SkillTreeClientState.points+" очков развития",left+20,height-38,0xFFFFD98A);
    g.drawString(font,"Открой предыдущий навык, чтобы продолжить ветку",left+188,height-38,0xFFB7C7DC);
    int cardW=126,cardH=76,gap=9,total=cardW*3+gap*2,start=cx-total/2,top=105;
    Skill hovered=null;
    for(int i=0;i<visibleSkills.size();i++){Skill s=visibleSkills.get(i);int x=start+(i%3)*(cardW+gap),y=top+(i/3)*(cardH+gap);boolean bought=SkillTreeClientState.unlocked.contains(s.name());boolean ready=s.prerequisite==null||SkillTreeClientState.unlocked.contains(s.prerequisite.name());
     if(mx>=x&&mx<=x+cardW&&my>=y&&my<=y+cardH)hovered=s;
     int color=bought?0xFF173F3B:(ready?0xFF263D5C:0xFF202B3D);
     g.fillGradient(x,y,x+cardW,y+cardH,color,0xFF101A2B);
     int edge=bought?0xFF70D5A9:(ready?0xFFD8B16A:0xFF536176);
     g.fill(x,y,x+cardW,y+2,edge);g.fill(x,y,x+2,y+cardH,edge);g.fill(x+cardW-2,y,x+cardW,y+cardH,0xFF0A1220);g.fill(x,y+cardH-2,x+cardW,y+cardH,0xFF0A1220);
     g.drawString(font,s.title,x+7,y+10,bought?0xFF9FF0C9:0xFFFFFFFF);
     g.drawString(font,s.isActive()?"АКТИВНЫЙ НАВЫК":"Цена: "+s.cost+" очк.",x+7,y+29,s.isActive()?0xFFFFD98A:0xFFCBD6E5);
     String req=s.prerequisite==null?"Стартовый навык":(ready?"Предыдущий навык открыт":"Нужен: "+s.prerequisite.title);
     g.drawString(font,req,x+7,y+47,ready?0xFF8FD9C0:0xFFFFB38A);
    }
    if(hovered==null&&!visibleSkills.isEmpty())hovered=visibleSkills.get(0);
    if(hovered!=null){
     int dy=height-108;g.fill(left+12,dy,right-12,height-51,0xFF0D1726);g.fill(left+12,dy,right-12,dy+2,0xFFD8A85C);
     g.drawString(font,hovered.title+"  ·  "+hovered.cost+" очков",left+20,dy+9,0xFFFFD98A);
     int lineY=dy+23;for(var line:font.split(Component.literal(hovered.description),right-left-40)){g.drawString(font,line,left+20,lineY,0xFFE0E8F2);lineY+=10;if(lineY>height-57)break;}
    }
    g.drawString(font,"Наведи курсор на способность, чтобы прочитать описание",left+18,height-48,0xFF9EADC0);
   }
  }
  super.render(g,mx,my,partial);
 }
 @Override public boolean isPauseScreen(){return false;}
}