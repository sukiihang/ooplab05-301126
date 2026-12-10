public interface Necklace extends Accessory {
    double getspBonusSpATK();
    @Override
    default void accStatus() {
        Accessory.super.accStatus();
        IO.println("SpBonus Sp.ATK: " + getspBonusSpATK() + "%");
    }
}

/*
 * getspBonusSpATK()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัสพิเศษเป็นเปอร์เซ็นต์สำหรับ Sp.ATK (double)
 * Side Effects - ไม่มี
 *
 * accStatus() (Necklace)
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - พิมพ์ข้อมูลโบนัสพื้นฐานจาก Accessory.super.accStatus() พร้อมเพิ่มบรรทัดแสดง SpBonus Sp.ATK (%) ออกหน้าจอ
 */