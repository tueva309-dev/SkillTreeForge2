package com.example.skilltree;
public enum SkillSubclass {
 WARRIOR_GUARDIAN(SkillClass.WARRIOR,"Страж","Щиты, броня и защита союзников"),
 WARRIOR_BERSERKER(SkillClass.WARRIOR,"Берсерк","Ярость, риск и сокрушительный урон"),
 MAGE_ELEMENTALIST(SkillClass.MAGE,"Элементалист","Стихии и разрушительные заклинания"),
 MAGE_ARCANIST(SkillClass.MAGE,"Арканист","Контроль и тайная энергия"),
 ARCHER_SNIPER(SkillClass.ARCHER,"Снайпер","Точность и дальние выстрелы"),
 ARCHER_RANGER(SkillClass.ARCHER,"Следопыт","Мобильность и выживание"),
 ASSASSIN_DUELIST(SkillClass.ASSASSIN,"Дуэлянт","Быстрые атаки и критические удары"),
 ASSASSIN_PHANTOM(SkillClass.ASSASSIN,"Фантом","Скорость, уклонение и скрытность"),
 MINER_GEOLOGIST(SkillClass.MINER,"Геолог","Руды и эффективная добыча"),
 MINER_DEEP_DELVER(SkillClass.MINER,"Исследователь глубин","Выживание и поиск в пещерах"),
 ALCHEMIST_MEDIC(SkillClass.ALCHEMIST,"Медик","Лечение и поддержка"),
 ALCHEMIST_TRANSMUTER(SkillClass.ALCHEMIST,"Трансмутатор","Эликсиры и усиления");
 public final SkillClass owner; public final String title,description;
 SkillSubclass(SkillClass owner,String title,String description){this.owner=owner;this.title=title;this.description=description;}
 public static SkillSubclass byId(String id){try{return valueOf(id);}catch(Exception e){return null;}}
}