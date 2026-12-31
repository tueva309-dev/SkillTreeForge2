package com.example.skilltree;

import java.util.*;

public enum Skill {
    POWER("Сила", "Увеличивает урон в ближнем бою", 1, null),
    VITALITY("Живучесть", "Увеличивает максимальное здоровье", 2, POWER),
    MINING("Шахтёр", "Даёт эффект ускорения добычи", 1, null),
    ARCHERY("Меткость", "Даёт скорость и улучшает стрельбу", 2, MINING);

    public final String title, description;
    public final int cost;
    public final Skill prerequisite;
    Skill(String title, String description, int cost, Skill prerequisite) {
        this.title=title; this.description=description; this.cost=cost; this.prerequisite=prerequisite;
    }
    public static Optional<Skill> byId(String id) {
        try { return Optional.of(valueOf(id)); } catch (Exception e) { return Optional.empty(); }
    }
}
