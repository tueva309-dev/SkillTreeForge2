package com.example.skilltree;

public enum SkillClass {
    WARRIOR("Воин", "Сила, стойкость и ближний бой"),
    MAGE("Маг", "Магия, мана и стихийный урон"),
    ARCHER("Лучник", "Меткость, скорость и дальний бой"),
    ASSASSIN("Ассасин", "Скрытность, критические удары"),
    MINER("Шахтёр", "Добыча, руды и выживание под землёй"),
    ALCHEMIST("Алхимик", "Зелья, усиления и алхимия");

    public final String title;
    public final String description;
    SkillClass(String title, String description) {
        this.title = title;
        this.description = description;
    }
    public static SkillClass byId(String id) {
        try { return valueOf(id); } catch (Exception e) { return null; }
    }
}