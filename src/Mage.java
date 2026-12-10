public interface Mage extends Character{
    void castSpell(Character target);
    void armorBreak(Character target);
}

/*
 * castSpell(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= maxMana / 4 จะลด Mana maxMana / 4, สร้างดาเมจ (Sp.ATK * 1.5) + (maxMana / 4) ให้ target และพิมพ์ "cast spell" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 *
 * armorBreak(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 20 จะลด Mana 20, สร้างดาเมจ (Sp.ATK * 1.2) + (target.getDef() * 1.5) ให้ target และพิมพ์ "armor break" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 */