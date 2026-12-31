package com.example.skilltree;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class SkillTreeScreen extends Screen {
    private static final String[] BRANCHES={"Воин","Маг","Лучник","Убийца","Шахтёр","Алхимик"};
    private int selectedBranch=0;
    private String message="Выбери ветку и открывай навыки за уровни опыта";
    public SkillTreeScreen() { super(Component.literal("Дерево навыков — Arcane Ascension")); }
    private boolean unlocked(Skill s) { return SkillProgress.has(s.name()); }

    @Override public void render(GuiGraphics g,int mx,int my,float partial) {
        renderBackground(g);
        int cx=width/2, panelW=Math.min(560,width-16), left=cx-panelW/2, top=Math.max(12,height/2-145);
        g.fill(left,top,left+panelW,top+286,0xF0181D2B);
        g.fill(left,top,left+panelW,top+3,0xFF8A6BD1);
        g.drawCenteredString(font,"ARCANE ASCENSION",cx,top+12,0xFFE7D9FF);
        g.drawCenteredString(font,"ДЕРЕВО НАВЫКОВ  •  6 ПУТЕЙ РАЗВИТИЯ",cx,top+29,0xFFFFFFFF);
        int gap=3, tabW=(panelW-20-gap*5)/6;
        for(int i=0;i<BRANCHES.length;i++) {
            int x=left+10+i*(tabW+gap), y=top+49;
            g.fill(x,y,x+tabW,y+24,i==selectedBranch?0xFF6950A2:0xFF30394D);
            g.drawCenteredString(font,BRANCHES[i],x+tabW/2,y+8,0xFFFFFFFF);
        }
        Skill[] skills=Skill.inBranch(BRANCHES[selectedBranch]);
        int cardW=Math.min(225,(panelW-42)/2), startX=cx-cardW-6, startY=top+91;
        for(int i=0;i<skills.length;i++) {
            Skill s=skills[i]; int x=startX+(i%2)*(cardW+12), y=startY+(i/2)*67;
            boolean done=unlocked(s), available=s.prerequisite==null||unlocked(s.prerequisite);
            g.fill(x,y,x+cardW,y+56,done?0xFF245D49:(available?0xFF35466A:0xFF292F3D));
            g.fill(x,y,x+3,y+56,done?0xFF54D69A:0xFF9276D2);
            g.drawString(font,(i+1)+". "+s.title,x+10,y+7,0xFFFFFFFF);
            g.drawString(font,done?"ОТКРЫТО":"Цена: "+s.cost+" ур. опыта",x+10,y+23,0xFFE5DDF5);
            g.drawString(font,s.description,x+10,y+39,0xFFCFD3E0);
        }
        g.drawCenteredString(font,message,cx,top+239,0xFFE4DDF2);
        g.drawCenteredString(font,"Нажми K или ESC, чтобы закрыть",cx,top+258,0xFF9CA5B8);
        super.render(g,mx,my,partial);
    }

    @Override public boolean mouseClicked(double mx,double my,int button) {
        if(button!=0) return super.mouseClicked(mx,my,button);
        int cx=width/2, panelW=Math.min(560,width-16), left=cx-panelW/2, top=Math.max(12,height/2-145);
        int gap=3, tabW=(panelW-20-gap*5)/6;
        for(int i=0;i<BRANCHES.length;i++) {
            int x=left+10+i*(tabW+gap);
            if(mx>=x&&mx<=x+tabW&&my>=top+49&&my<=top+73) {
                selectedBranch=i; message="Ветка: "+BRANCHES[i]; return true;
            }
        }
        Skill[] skills=Skill.inBranch(BRANCHES[selectedBranch]);
        int cardW=Math.min(225,(panelW-42)/2), startX=cx-cardW-6, startY=top+91;
        for(int i=0;i<skills.length;i++) {
            Skill s=skills[i]; int x=startX+(i%2)*(cardW+12), y=startY+(i/2)*67;
            if(mx<x||mx>x+cardW||my<y||my>y+56) continue;
            if(unlocked(s)) message="Уже открыто: "+s.title;
            else if(s.prerequisite!=null&&!unlocked(s.prerequisite)) message="Сначала открой: "+s.prerequisite.title;
            else if(minecraft.player==null||minecraft.player.experienceLevel<s.cost) message="Не хватает уровней опыта";
            else { Network.unlock(s.name()); message="Запрос на открытие: "+s.title; }
            return true;
        }
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean keyPressed(int keyCode,int scanCode,int modifiers) {
        if(keyCode==GLFW.GLFW_KEY_K||keyCode==GLFW.GLFW_KEY_ESCAPE) { onClose(); return true; }
        return super.keyPressed(keyCode,scanCode,modifiers);
    }
    @Override public boolean isPauseScreen() { return false; }
}
