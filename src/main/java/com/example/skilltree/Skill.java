package com.example.skilltree;
import java.util.Optional;
public enum Skill {
 WARRIOR_POWER(SkillClass.WARRIOR,"Мощный удар","Урон ближнего боя увеличен",1,null),
 WARRIOR_VITALITY(SkillClass.WARRIOR,"Закалка","Максимальное здоровье +4",2,WARRIOR_POWER),
 WARRIOR_RAGE(SkillClass.WARRIOR,"Ярость","Сила I в бою",3,WARRIOR_VITALITY),
 MAGE_SPARK(SkillClass.MAGE,"Искра","Скорость передвижения мага",1,null),
 MAGE_WARD(SkillClass.MAGE,"Магический щит","Сопротивление урону",2,MAGE_SPARK),
 MAGE_ARCANE(SkillClass.MAGE,"Тайная сила","Усиленная защита",3,MAGE_WARD),
 ARCHER_AIM(SkillClass.ARCHER,"Меткий глаз","Скорость при прицеливании",1,null),
 ARCHER_HUNTER(SkillClass.ARCHER,"Охотник","Бонус скорости",2,ARCHER_AIM),
 ARCHER_PIERCE(SkillClass.ARCHER,"Пробивающий выстрел","Сила при стрельбе",3,ARCHER_HUNTER),
 ASSASSIN_SHADOW(SkillClass.ASSASSIN,"Тень","Скорость передвижения",1,null),
 ASSASSIN_CRIT(SkillClass.ASSASSIN,"Точный удар","Урон ближнего боя увеличен",2,ASSASSIN_SHADOW),
 ASSASSIN_VANISH(SkillClass.ASSASSIN,"Исчезновение","Сопротивление в бою",3,ASSASSIN_CRIT),
 MINER_HASTE(SkillClass.MINER,"Быстрая кирка","Ускорение добычи",1,null),
 MINER_VEIN(SkillClass.MINER,"Жила руды","Ускорение добычи II",2,MINER_HASTE),
 MINER_ENDURANCE(SkillClass.MINER,"Подземная стойкость","Сопротивление под землёй",3,MINER_VEIN),
 ALCHEMIST_BREW(SkillClass.ALCHEMIST,"Зельевар","Скорость передвижения",1,null),
 ALCHEMIST_TONIC(SkillClass.ALCHEMIST,"Тоник","Сопротивление урону",2,ALCHEMIST_BREW),
 ALCHEMIST_MASTER(SkillClass.ALCHEMIST,"Мастер эликсиров","Усиленная стойкость",3,ALCHEMIST_TONIC);
 public final SkillClass owner; public final String title,description; public final int cost; public final Skill prerequisite;
 Skill(SkillClass o,String t,String d,int c,Skill p){owner=o;title=t;description=d;cost=c;prerequisite=p;}
 public static Optional<Skill> byId(String id){try{return Optional.of(valueOf(id));}catch(Exception e){return Optional.empty();}}
}