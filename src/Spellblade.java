public interface Spellblade extends Character{
    void enchantBlade();
    void magicSlash(Character target);
}

/*
 * enchantBlade()
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 15 จะลด Mana 15, เพิ่ม ATK และ Sp.ATK อย่างละ 15% และพิมพ์ "enchant blade" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 *
 * magicSlash(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 20 จะลด Mana 20, สร้างดาเมจ (ATK * 0.5) + (Sp.ATK * 0.65) + (Manaหลังหัก / 3) ให้ target และพิมพ์ "magic slash" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 */