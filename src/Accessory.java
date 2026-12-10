public interface Accessory {
    String getName();
    double getBonusHP();
    double getBonusATK();
    double getBonusSpATK();
    double getBonusMana();
    double getBonusDef();
    double getBonusSPD();
    default void accStatus() {
        IO.println("=== Accessory Status ===");
        IO.println("Name          : " + getName());
        IO.println("Bonus HP      : " + getBonusHP());
        IO.println("Bonus ATK     : " + getBonusATK());
        IO.println("Bonus Sp.ATK  : " + getBonusSpATK());
        IO.println("Bonus Mana    : " + getBonusMana());
        IO.println("Bonus Def     : " + getBonusDef());
        IO.println("Bonus SPD     : " + getBonusSPD());
    }
}

/*
 * getName()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าชื่อของเครื่องประดับ (String)
 * Side Effects - ไม่มี
 *
 * getBonusHP()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัส HP ของเครื่องประดับ (double)
 * Side Effects - ไม่มี
 *
 * getBonusATK()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัส ATK ของเครื่องประดับ (double)
 * Side Effects - ไม่มี
 *
 * getBonusSpATK()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัส Sp.ATK ของเครื่องประดับ (double)
 * Side Effects - ไม่มี
 *
 * getBonusMana()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัส Mana ของเครื่องประดับ (double)
 * Side Effects - ไม่มี
 *
 * getBonusDef()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัส Def ของเครื่องประดับ (double)
 * Side Effects - ไม่มี
 *
 * getBonusSPD()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัส SPD ของเครื่องประดับ (double)
 * Side Effects - ไม่มี
 *
 * accStatus()
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - พิมพ์ชื่อและค่าโบนัสพื้นฐานทั้ง 6 ค่าของเครื่องประดับออกหน้าจอ
 */