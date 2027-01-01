package com.example.skilltree;
import java.util.Optional;
public enum Skill {
 WARRIOR_POWER(SkillClass.WARRIOR,"Мощный удар","Тренировка силы делает каждый удар мечом и топором опаснее. Пассивно повышает эффективность ближнего боя.",1,null),
 WARRIOR_VITALITY(SkillClass.WARRIOR,"Закалка","Изнурительные тренировки укрепили тело. Максимальный запас здоровья увеличивается на 4 единицы (2 сердца).",2,WARRIOR_POWER),
 WARRIOR_RAGE(SkillClass.WARRIOR,"Ярость","Берсерк пробуждает внутреннюю ярость. Даёт эффект Силы I, повышая урон в ближнем бою.",3,WARRIOR_VITALITY),
 WARRIOR_SHIELD(SkillClass.WARRIOR,"Несокрушимый щит","Вы научились принимать удар на щит и броню. Даёт эффект Сопротивления I, уменьшая входящий урон.",2,WARRIOR_POWER),
 WARRIOR_REGEN(SkillClass.WARRIOR,"Боевой дух","Воля не позволяет сдаться даже после тяжёлой схватки. Даёт эффект Регенерации I и постепенно восстанавливает здоровье.",3,WARRIOR_SHIELD),
 WARRIOR_CHARGE(SkillClass.WARRIOR,"Натиск","Воин стремительно сближается с противником. Даёт эффект Скорости I, помогая быстрее перемещаться и преследовать врагов.",3,WARRIOR_RAGE),
 MAGE_SPARK(SkillClass.MAGE,"Искра","Первые уроки магии пробуждают энергию внутри героя. Даёт эффект Скорости I для более быстрого перемещения.",1,null),
 MAGE_WARD(SkillClass.MAGE,"Магический щит","Маг окружает себя защитным полем тайной энергии. Даёт эффект Сопротивления I и снижает получаемый урон.",2,MAGE_SPARK),
 MAGE_ARCANE(SkillClass.MAGE,"Тайная сила","Вы овладели частью древних знаний. Магическая энергия укрепляет тело и помогает выдерживать опасные столкновения.",3,MAGE_WARD),
 MAGE_MANA(SkillClass.MAGE,"Поток маны","Ровный поток маны ускоряет движения и позволяет легче менять позицию во время приключений. Даёт Скорость I.",2,MAGE_SPARK),
 MAGE_FROST(SkillClass.MAGE,"Ледяное дыхание","Холодная энергия окружает мага защитной аурой. Помогает пережить опасные встречи и снижает входящий урон.",3,MAGE_MANA),
 MAGE_OVERLOAD(SkillClass.MAGE,"Перегрузка","Маг на коротком внутреннем пределе усиливает тело магической энергией. Даёт эффекты Силы I и Скорости I.",3,MAGE_ARCANE),
 ARCHER_AIM(SkillClass.ARCHER,"Меткий глаз","Постоянная практика улучшает реакцию и контроль над оружием. Это первая ступень мастерства лучника.",1,null),
 ARCHER_HUNTER(SkillClass.ARCHER,"Охотник","Следопыт умеет двигаться быстро, не теряя цель из виду. Даёт эффект Скорости I для преследования добычи.",2,ARCHER_AIM),
 ARCHER_PIERCE(SkillClass.ARCHER,"Пробивающий выстрел","Лучник вкладывает больше силы в каждый выстрел. Даёт эффект Силы I; особенно полезно в опасных стычках.",3,ARCHER_HUNTER),
 ARCHER_QUIVER(SkillClass.ARCHER,"Быстрый колчан","Отточенные движения позволяют быстрее менять позицию и готовиться к следующему выстрелу. Даёт Скорость I.",2,ARCHER_AIM),
 ARCHER_TRACKER(SkillClass.ARCHER,"Следопыт","Вы научились проходить большие расстояния и быстро уходить от опасности. Усиливает мобильность эффектом Скорости I.",3,ARCHER_QUIVER),
 ARCHER_FOCUS(SkillClass.ARCHER,"Концентрация","Полная сосредоточенность помогает действовать решительно в бою. Даёт эффект Силы I.",3,ARCHER_PIERCE),
 ASSASSIN_SHADOW(SkillClass.ASSASSIN,"Тень","Убийца двигается легко и бесшумно, стараясь всегда оставаться на шаг впереди. Даёт эффект Скорости I.",1,null),
 ASSASSIN_CRIT(SkillClass.ASSASSIN,"Точный удар","Вы изучили уязвимые места противников. Навык усиливает боевую эффективность и открывает путь к более опасным приёмам.",2,ASSASSIN_SHADOW),
 ASSASSIN_VANISH(SkillClass.ASSASSIN,"Исчезновение","После атаки убийца быстро уходит из-под ответного удара. Даёт эффект Сопротивления I для дополнительной защиты.",3,ASSASSIN_CRIT),
 ASSASSIN_REFLEX(SkillClass.ASSASSIN,"Рефлексы","Молниеносная реакция помогает уклоняться и менять позицию. Даёт эффект Скорости I.",2,ASSASSIN_SHADOW),
 ASSASSIN_POISON(SkillClass.ASSASSIN,"Яд","Тёмные настойки и грязные приёмы усиливают натиск убийцы. Даёт эффект Силы I; отдельный эффект отравления пока не применяется.",3,ASSASSIN_REFLEX),
 ASSASSIN_EXECUTE(SkillClass.ASSASSIN,"Казнь","Убийца не оставляет противнику шанса после успешного сближения. Усиливает боевой потенциал эффектом Силы I.",3,ASSASSIN_VANISH),
 MINER_HASTE(SkillClass.MINER,"Быстрая кирка","Вы привыкли работать с камнем и рудой. Даёт эффект Спешки I, ускоряющий разрушение блоков.",1,null),
 MINER_VEIN(SkillClass.MINER,"Жила руды","Опытный шахтёр добывает полезные ископаемые быстрее. Даёт эффект Спешки II и заметно ускоряет работу киркой.",2,MINER_HASTE),
 MINER_ENDURANCE(SkillClass.MINER,"Подземная стойкость","Долгие экспедиции закалили вас. Эффект Сопротивления I помогает пережить встречи с монстрами в шахтах.",3,MINER_VEIN),
 MINER_LANTERN(SkillClass.MINER,"Глаз шахтёра","Глаза привыкли к темноте глубоких пещер. Даёт постоянное Ночное зрение, пока навык открыт.",2,MINER_HASTE),
 MINER_FORTUNE(SkillClass.MINER,"Удачливая рука","Уверенная работа инструментом помогает добывать блоки быстрее. Даёт эффект Спешки I; дополнительная удача на дроп пока не добавлена.",3,MINER_LANTERN),
 MINER_STONE_SKIN(SkillClass.MINER,"Каменная кожа","Тело стало твёрдым, словно глубинный камень. Даёт эффект Сопротивления I и уменьшает получаемый урон.",3,MINER_ENDURANCE),
 ALCHEMIST_BREW(SkillClass.ALCHEMIST,"Зельевар","Основы алхимии помогают поддерживать силы в долгих путешествиях. Даёт эффект Скорости I.",1,null),
 ALCHEMIST_TONIC(SkillClass.ALCHEMIST,"Тоник","Защитный тоник укрепляет организм перед опасной вылазкой. Даёт эффект Сопротивления I.",2,ALCHEMIST_BREW),
 ALCHEMIST_MASTER(SkillClass.ALCHEMIST,"Мастер эликсиров","Мастер знает, как раскрыть потенциал сложных составов. Пассивно поддерживает защиту и готовит путь к высшей алхимии.",3,ALCHEMIST_TONIC),
 ALCHEMIST_HEAL(SkillClass.ALCHEMIST,"Целебный настой","Смесь целебных трав постепенно возвращает силы. Даёт эффект Регенерации I и помогает восстановить здоровье.",2,ALCHEMIST_BREW),
 ALCHEMIST_PURIFY(SkillClass.ALCHEMIST,"Очищение","Очищающий состав укрепляет организм против опасностей. Даёт эффект Сопротивления I.",3,ALCHEMIST_HEAL),
 ALCHEMIST_CATALYST(SkillClass.ALCHEMIST,"Катализатор","Редкий катализатор ускоряет реакции и усиливает тело. Даёт эффект Силы I.",3,ALCHEMIST_MASTER);
 public final SkillClass owner; public final String title,description; public final int cost; public final Skill prerequisite;
 Skill(SkillClass o,String t,String d,int c,Skill p){owner=o;title=t;description=d;cost=c;prerequisite=p;}
 public static Optional<Skill> byId(String id){try{return Optional.of(valueOf(id));}catch(Exception e){return Optional.empty();}}
}