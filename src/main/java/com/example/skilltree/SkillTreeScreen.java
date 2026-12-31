package com.example.skilltree;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import java.util.*;

public class SkillTreeScreen extends Screen {
    private final Set<Skill> locallyUnlocked = new HashSet<>();
    private String message = "Нажми на навык, чтобы потратить уровни опыта";
    public SkillTreeScreen() { super(Component.literal("Дерево навыков")); }
    private boolean unlocked(Skill s) {
        if (locallyUnlocked.contains(s)) return true;
        var p=Minecraft.getInstance().player;
        return p!=null && p.getPersistentData().getCompound("skilltree").getBoolean(s.name());
    }
    @Override public void render(GuiGraphics g, int mx, int my, float partial) {
        renderBackground(g);
        int cx=width/2, top=height/2-105;
        g.fill(cx-180, top-35, cx+180, top+220, 0xEE171B27);
        g.drawCenteredString(font, "ДЕРЕВО НАВЫКОВ", cx, top-22, 0xFFFFFF);
        drawNode(g, Skill.POWER, cx-115, top+25, mx,my);
        drawNode(g, Skill.VITALITY, cx-115, top+135, mx,my);
        drawNode(g, Skill.MINING, cx+115, top+25, mx,my);
        drawNode(g, Skill.ARCHERY, cx+115, top+135, mx,my);
        g.fill(cx-4,top+69,cx+4,top+135,0xFF68758C);
        g.drawCenteredString(font, message, cx, top+194, 0xFFD8D8D8);
        super.render(g,mx,my,partial);
    }
    private void drawNode(GuiGraphics g, Skill s, int x, int y, int mx, int my) {
        boolean done=unlocked(s), hover=mx>=x-48&&mx<=x+48&&my>=y-30&&my<=y+30;
        int color=done?0xFF267C50:(hover?0xFF526A9B:0xFF343D52);
        g.fill(x-48,y-30,x+48,y+30,color);
        g.drawCenteredString(font,s.title,x,y-18,0xFFFFFFFF);
        g.drawCenteredString(font,done?"ОТКРЫТО":"Цена: "+s.cost+" ур.",x,y+3,0xFFE5E5E5);
        if (hover) g.drawCenteredString(font,s.description,x,y+38,0xFFFFFFFF);
    }
    @Override public boolean mouseClicked(double mx,double my,int button) {
        if (button!=0) return super.mouseClicked(mx,my,button);
        int cx=width/2, top=height/2-105;
        Skill[] skills={Skill.POWER,Skill.VITALITY,Skill.MINING,Skill.ARCHERY};
        int[][] pos={{cx-115,top+25},{cx-115,top+135},{cx+115,top+25},{cx+115,top+135}};
        for(int i=0;i<skills.length;i++) {
            Skill s=skills[i]; int x=pos[i][0],y=pos[i][1];
            if(mx>=x-48&&mx<=x+48&&my>=y-30&&my<=y+30) {
                if(unlocked(s)) message="Этот навык уже открыт";
                else if(s.prerequisite!=null&&!unlocked(s.prerequisite)) message="Сначала открой: "+s.prerequisite.title;
                else if(minecraft.player.experienceLevel<s.cost) message="Не хватает уровней опыта";
                else { Network.unlock(s.name()); locallyUnlocked.add(s); message="Навык открыт: "+s.title; }
                return true;
            }
        }
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean isPauseScreen() { return false; }
}
