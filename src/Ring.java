public interface Ring extends Accessory{
    double getspBonusATK();
    @Override
    default void accStatus() {
        Accessory.super.accStatus();
        IO.println("SpBonus  ATK  : " + getspBonusATK() + "%");
    }
}

/*
 * getspBonusATK()
 * Preconditions - ไม่มี
 * Postconditions - คืนค่าโบนัสพิเศษเป็นเปอร์เซ็นต์สำหรับ ATK (double)
 * Side Effects - ไม่มี
 *
 * accStatus() (Ring)
 * Preconditions - ไม่มี
 * Postconditions - ไม่มี (void)
 * Side Effects - พิมพ์ข้อมูลโบนัสพื้นฐานจาก Accessory.super.accStatus() พร้อมเพิ่มบรรทัดแสดง SpBonus ATK (%) ออกหน้าจอ
 */
