public interface Character {
        double getHP();
        double getmaxHP();
        double getATK();
        double getSpATK();
        double getMana();
        double getmaxMana();
        double getDef();
        double getSPD();
        int getLevel();
        boolean getEquip();
        String getAccname();
        void levelUp();
        void equipRing(AttackRing ring);
        void equipNecklace(MagicNecklace necklace);
        void unequipAccessory();
        void normalAttack(Character target);
        void takedmg(double dmg);

        default void charStatus() {
            IO.println("=== Character Status ===");
            IO.println("Level     : " + getLevel());
            IO.println("HP        : " + getHP() + "/" + getmaxHP());
            IO.println("ATK       : " + getATK());
            IO.println("Sp.ATK    : " + getSpATK());
            IO.println("Mana      : " + getMana() + "/" + getmaxMana());
            IO.println("Def       : " + getDef());
            IO.println("SPD       : " + getSPD());
            if(getEquip()){
                IO.println("Equipment : " + getAccname());
            }
        }
    }
/*
 * getHP()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าพลังชีวิต (HP) ปัจจุบันของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getmaxHP()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าพลังชีวิตสูงสุด (Max HP) ของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getATK()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าพลังโจมตีกายภาพ (ATK) ปัจจุบันของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getSpATK()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าพลังโจมตีเวท (Sp.ATK) ปัจจุบันของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getMana()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่ามานา (Mana) ปัจจุบันของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getmaxMana()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่ามานาสูงสุด (Max Mana) ของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getDef()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าพลังป้องกัน (Def) ปัจจุบันของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getSPD()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าความเร็ว (SPD) ปัจจุบันของตัวละคร (double)
 * Side Effects - ไม่มี
 *
 * getLevel()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าระดับเลเวลปัจจุบันของตัวละคร (int, มากกว่าหรือเท่ากับ 1)
 * Side Effects - ไม่มี
 *
 * getEquip()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่า true หากสวมใส่เครื่องประดับอยู่ และ false หากไม่ได้สวมใส่ (boolean)
 * Side Effects - ไม่มี
 *
 * getAccname()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าชื่อเครื่องประดับที่สวมใส่อยู่ หรือ "None" หากไม่ได้สวมใส่ (String)
 * Side Effects - ไม่มี
 *
 * levelUp()
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - เพิ่มเลเวลขึ้น 1 และเพิ่มค่าสถานะพื้นฐานตามอัตราเติบโตของแต่ละอาชีพ
 *
 * equipRing(AttackRing ring)
 * Preconditions - ring != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หากยังไม่ได้สวมใส่เครื่องประดับ จะสวมใส่ ring, บวกโบนัสทุกสถานะ และคูณเพิ่ม ATK ตามเปอร์เซ็นต์ spBonusATK (หากใส่อยู่แล้วจะไม่เปลี่ยนสถานะ)
 *
 * equipNecklace(MagicNecklace necklace)
 * Preconditions - necklace != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หากยังไม่ได้สวมใส่เครื่องประดับ จะสวมใส่ necklace, บวกโบนัสทุกสถานะ และคูณเพิ่ม Sp.ATK ตามเปอร์เซ็นต์ spBonusSpATK (หากใส่อยู่แล้วจะไม่เปลี่ยนสถานะ)
 *
 * unequipAccessory()
 * Preconditions - ไม่มี (กรณีสวมใส่อยู่ ค่า spBonus ต้องไม่เท่ากับ -100)
 * Postconditions - ไม่มี (void)
 * Side Effects - หากสวมใส่เครื่องประดับอยู่ จะยกเลิกโบนัสเปอร์เซ็นต์และหักค่าโบนัสทุกสถานะออก แล้วตั้งสถานะเป็นไม่สวมใส่
 *
 * takedmg(double dmg)
 * Preconditions - dmg >= 0
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก dmg > Def * 0.5 จะลด HP ลงเท่ากับ dmg - (Def * 0.5) โดยไม่ให้ HP ต่ำกว่า 0
 *
 * normalAttack(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - สร้างความเสียหายเท่ากับ ATK ให้แก่ target, ฟื้นฟู Mana ของผู้โจมตีตามสูตรของแต่ละอาชีพ (ไม่เกิน Max Mana) และพิมพ์ "attack" ออกหน้าจอ
 *
 * charStatus()
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - พิมพ์ค่าสถานะทั้งหมดของตัวละคร (Level, HP, ATK, Sp.ATK, Mana, Def, SPD และชื่ออุปกรณ์หากสวมใส่) ออกหน้าจอ
 */

