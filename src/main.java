void main() {
    WarriorClass warrior = new WarriorClass();
    SwordmanClass swordman = new SwordmanClass();
    PaladinClass paladin = new PaladinClass();
    MageClass mage = new MageClass();
    SpellbladeClass spellblade = new SpellbladeClass();

    AttackRing warriorRing = new AttackRing("Titan Iron Ring", 25, 6, 0, 0, 5, 0, 10);
    AttackRing swordmanRing = new AttackRing("Gale Strike Ring", 0, 5, 0, 10, 0, 7, 12);
    MagicNecklace paladinNeck = new MagicNecklace("Sacred Aegis Necklace", 20, 2, 4, 15, 5, 0, 10);
    MagicNecklace mageNeck = new MagicNecklace("Astral Mind Necklace", 0, 0, 8, 25, 0, 2, 15);
    AttackRing sbRing = new AttackRing("Runeblade Ring", 10, 5, 4, 10, 2, 3, 10);
    MagicNecklace sbNeck = new MagicNecklace("Spellweaver Necklace", 10, 3, 6, 15, 0, 2, 12);

    IO.println("========== TEST 1: ACCESSORY & UNEQUIP ==========");
    warriorRing.accStatus();
    IO.println("Warrior ATK before equip : " + warrior.getATK());
    warrior.equipRing(warriorRing);
    IO.println("Warrior ATK after equip  : " + warrior.getATK());
    warrior.unequipAccessory();
    IO.println("Warrior ATK after unequip: " + warrior.getATK());

    IO.println("\nPaladin Sp.ATK before equip : " + paladin.getSpATK());
    paladin.equipNecklace(paladinNeck);
    IO.println("Paladin Sp.ATK after equip  : " + paladin.getSpATK());
    paladin.unequipAccessory();
    IO.println("Paladin Sp.ATK after unequip: " + paladin.getSpATK());

    warrior.equipRing(warriorRing);
    swordman.equipRing(swordmanRing);
    paladin.equipNecklace(paladinNeck);
    mage.equipNecklace(mageNeck);

    IO.println("\n========== TEST 2: SPELLBLADE EQUIPMENT ==========");
    spellblade.equipRing(sbRing);
    IO.println("spell blade");
    spellblade.charStatus();
    spellblade.unequipAccessory();
    spellblade.equipNecklace(sbNeck);
    IO.println("spell blade");
    spellblade.charStatus();

    IO.println("\n========== TEST 3: LEVEL UP ==========");
    warrior.levelUp();
    paladin.levelUp();
    mage.levelUp();
    IO.println("warrior");
    warrior.charStatus();
    IO.println("paladin");
    paladin.charStatus();
    IO.println("mage");
    mage.charStatus();

    IO.println("\n========== TEST 5: COMBAT & SKILLS ==========");
    swordman.quickStrike(paladin);
    swordman.doubleslash(paladin);
    IO.println("paladin");
    paladin.charStatus();
    paladin.heal();
    paladin.punish(swordman);
    IO.println("paladin");
    paladin.charStatus();
    IO.println("swordman");
    swordman.charStatus();
    mage.castSpell(warrior);
    mage.armorBreak(warrior);
    IO.println("warrior");
    warrior.charStatus();
    spellblade.enchantBlade();
    spellblade.magicSlash(mage);
    IO.println("spellblade");
    spellblade.charStatus();
    IO.println("mage");
    mage.charStatus();

    IO.println("\n========== TEST 6: LOW MANA CHECK ==========");
    for (int i = 0; i < 6; i++) {
        warrior.heavySlash(paladin);
    }
}