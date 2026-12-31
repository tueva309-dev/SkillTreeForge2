package com.example.skilltree;

import java.util.Optional;

public enum Skill {
    WARRIOR_POWER("Воин", "Сила бойца", "Увеличивает силу атаки.", 1, null),
    WARRIOR_GUARD("Воин", "Крепкая защита", "Снижает получаемый урон.", 2, WARRIOR_POWER),
    WARRIOR_VITALITY("Воин", "Закалённое тело", "Увеличивает максимум здоровья.", 3, WARRIOR_GUARD),
    WARRIOR_FURY("Воин", "Ярость титана", "Усиливает боевые навыки.", 5, WARRIOR_VITALITY),
    MAGE_MANA("Маг", "Искра маны", "Магическое начало: быстрее передвигайся.", 1, null),
    MAGE_FOCUS("Маг", "Концентрация", "Усиливает магическую специализацию.", 2, MAGE_MANA),
    MAGE_ARCANE("Маг", "Тайная энергия", "Повышает живучесть мага.", 3, MAGE_FOCUS),
    MAGE_ASCENSION("Маг", "Вознесение", "Высшая ступень магического пути.", 5, MAGE_ARCANE),
    ARCHER_AIM("Лучник", "Меткий глаз", "Ускоряет и улучшает стиль стрельбы.", 1, null),
    ARCHER_DRAW("Лучник", "Быстрая натяжка", "Повышает мобильность лучника.", 2, ARCHER_AIM),
    ARCHER_HUNTER("Лучник", "Охотник", "Укрепляет охотника.", 3, ARCHER_DRAW),
    ARCHER_EAGLE("Лучник", "Орлиный выстрел", "Вершина мастерства стрельбы.", 5, ARCHER_HUNTER),
    ASSASSIN_STEP("Убийца", "Тихий шаг", "Повышает скорость передвижения.", 1, null),
    ASSASSIN_SHADOW("Убийца", "Тень", "Даёт преимущество скрытному бойцу.", 2, ASSASSIN_STEP),
    ASSASSIN_CRIT("Убийца", "Смертельный выпад", "Усиливает атакующий стиль.", 3, ASSASSIN_SHADOW),
    ASSASSIN_PHANTOM("Убийца", "Фантом", "Высшая ступень пути тени.", 5, ASSASSIN_CRIT),
    MINER_HASTE("Шахтёр", "Быстрая добыча", "Ускоряет добычу блоков.", 1, null),
    MINER_VEIN("Шахтёр", "Жила руды", "Укрепляет шахтёра под землёй.", 2, MINER_HASTE),
    MINER_TREASURE("Шахтёр", "Чутьё сокровищ", "Улучшает выживание шахтёра.", 3, MINER_VEIN),
    MINER_MASTER("Шахтёр", "Повелитель недр", "Вершина шахтёрского пути.", 5, MINER_TREASURE),
    ALCHEMIST_BREW("Алхимик", "Основы алхимии", "Укрепляет алхимика.", 1, null),
    ALCHEMIST_REGEN("Алхимик", "Живительный настой", "Помогает восстанавливать силы.", 2, ALCHEMIST_BREW),
    ALCHEMIST_RESIST("Алхимик", "Эликсир стойкости", "Повышает защиту.", 3, ALCHEMIST_REGEN),
    ALCHEMIST_MASTER("Алхимик", "Философ", "Вершина алхимического пути.", 5, ALCHEMIST_RESIST);

    public final String branch, title, description;
    public final int cost;
    public final Skill prerequisite;
    Skill(String branch, String title, String description, int cost, Skill prerequisite) {
        this.branch=branch; this.title=title; this.description=description; this.cost=cost; this.prerequisite=prerequisite;
    }
    public static Optional<Skill> byId(String id) {
        try { return Optional.of(valueOf(id)); }
        catch (IllegalArgumentException | NullPointerException e) { return Optional.empty(); }
    }
    public static Skill[] inBranch(String branch) {
        return java.util.Arrays.stream(values()).filter(s -> s.branch.equals(branch)).toArray(Skill[]::new);
    }
}
