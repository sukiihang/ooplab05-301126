public interface Warrior extends Character{
    void heavySlash(Character target);
    void buff();
}

/*
 * heavySlash(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 8 จะลด Mana 8, สร้างดาเมจ ATK * 1.8 ให้ target และพิมพ์ "heavy slash" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 *
 * buff()
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 10 จะลด Mana 10, เพิ่ม ATK และ Def อย่างละ 20% และพิมพ์ "buff" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 */