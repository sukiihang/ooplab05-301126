public interface Paladin extends Character{
    void punish(Character target);
    void heal();
}

/*
 * punish(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 20 จะลด Mana 20, สร้างดาเมจ (ATK * 1.2) + (Def * 0.6) + (Sp.ATK * 0.4) ให้ target และพิมพ์ "punish" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 *
 * heal()
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 30 จะลด Mana 30, ฟื้นฟู HP เพิ่ม maxHP / 4 (ไม่เกิน Max HP) และพิมพ์ "heal" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 */