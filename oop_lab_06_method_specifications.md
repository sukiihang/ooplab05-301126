# 261200 Object-Oriented Programming Lab 06: Method Specifications

## 1.1 Interface: Character

### `getHP()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า HP ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getmaxHP()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า Max HP ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getATK()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า ATK ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getSpATK()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า Sp.ATK ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getMana()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า Mana ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getmaxMana()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า Max Mana ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getDef()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า Def ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getSPD()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า SPD ปัจจุบันของตัวละครในรูปแบบ `double`
- **Side Effects** - ไม่มี

### `getLevel()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าระดับเลเวลปัจจุบันของตัวละครเป็นจำนวนเต็ม `int` ($\ge 1$)
- **Side Effects** - ไม่มี

### `getEquip()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่า `true` หากตัวละครสวมใส่เครื่องประดับอยู่ และ `false` หากไม่ได้สวมใส่
- **Side Effects** - ไม่มี

### `getAccname()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าชื่อเครื่องประดับที่สวมใส่อยู่ หรือคืนค่า `"None"` หากไม่ได้สวมใส่
- **Side Effects** - ไม่มี

### `levelUp()`
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - เพิ่มเลเวลของตัวละครขึ้น 1 และเพิ่มค่าสถานะพื้นฐานตามอัตราเติบโตของแต่ละอาชีพ

### `equipRing(AttackRing ring)`
- **Preconditions** - `ring != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หากตัวละครยังไม่ได้สวมใส่เครื่องประดับใดๆ จะสวมใส่ `ring` เพิ่มค่าโบนัสทุกสถานะ และคูณเพิ่ม ATK ตามเปอร์เซ็นต์ `spBonusATK`; หากใส่อยู่แล้วจะไม่เปลี่ยนแปลงสถานะ

### `equipNecklace(MagicNecklace necklace)`
- **Preconditions** - `necklace != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หากตัวละครยังไม่ได้สวมใส่เครื่องประดับใดๆ จะสวมใส่ `necklace` เพิ่มค่าโบนัสทุกสถานะ และคูณเพิ่ม Sp.ATK ตามเปอร์เซ็นต์ `spBonusSpATK`; หากใส่อยู่แล้วจะไม่เปลี่ยนแปลงสถานะ

### `unequipAccessory()`
- **Preconditions** - ไม่มี (กรณีมีเครื่องประดับ ต้องมี `spBonus != -100`)
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หากสวมใส่เครื่องประดับอยู่ จะยกเลิกโบนัสเปอร์เซ็นต์และหักค่าโบนัสทุกสถานะของเครื่องประดับนั้นออก แล้วตั้งสถานะเป็นไม่สวมใส่

### `takedmg(double dmg)`
- **Preconditions** - $dmg \ge 0$
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $dmg > Def \times 0.5$ จะลด HP ลงเท่ากับ $dmg - (Def \times 0.5)$ โดยจำกัดค่าต่ำสุดของ HP ไว้ที่ 0

### `normalAttack(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - สร้างความเสียหายเท่ากับ ATK ให้แก่ `target` ฟื้นฟู Mana ของผู้โจมตีตามสูตรของแต่ละอาชีพ (ไม่เกิน `maxMana`) และพิมพ์ `"attack"` ออกหน้าจอ

### `charStatus()` (default)
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - พิมพ์ข้อมูลสถานะทั้งหมดของตัวละคร (Level, HP, ATK, Sp.ATK, Mana, Def, SPD และชื่ออุปกรณ์หากสวมใส่อยู่) ออกหน้าจอ

---

## 1.2 อาชีพเฉพาะและสกิล (Job Interfaces & Concrete Classes)

### `WarriorClass()`
- **Preconditions** - ไม่มี
- **Postconditions** - สร้างออบเจกต์ `WarriorClass` ใหม่
- **Side Effects** - กำหนดค่าเริ่มต้น Level 1, HP 150, ATK 25, Sp.ATK 5, Mana 40, Def 20, SPD 10, ไม่สวมใส่อุปกรณ์ (`levelUp`: +12 HP, +2 ATK, +0.5 Sp.ATK, +2 Mana, +1.25 Def, +0.5 SPD; `normalAttack`: +15 Mana)

### `Warrior.heavySlash(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 8$: ลด Mana 8, สร้างดาเมจ $ATK \times 1.8$ ให้ `target` และพิมพ์ `"heavy slash"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"` โดยไม่เปลี่ยนสถานะ

### `Warrior.buff()`
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 10$: ลด Mana 10, เพิ่ม ATK และ Def อย่างละ 20% และพิมพ์ `"buff"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `SwordmanClass()`
- **Preconditions** - ไม่มี
- **Postconditions** - สร้างออบเจกต์ `SwordmanClass` ใหม่
- **Side Effects** - กำหนดค่าเริ่มต้น Level 1, HP 120, ATK 20, Sp.ATK 7, Mana 50, Def 12, SPD 20, ไม่สวมใส่อุปกรณ์ (`levelUp`: +9 HP, +1.75 ATK, +0.5 Sp.ATK, +2 Mana, +0.75 Def, +1.5 SPD; `normalAttack`: +20 Mana)

### `Swordman.quickStrike(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 6$: ลด Mana 6, สร้างดาเมจ $(ATK \times 1.1) + SPD$ ให้ `target` และพิมพ์ `"quickStrike"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `Swordman.doubleslash(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 10$: ลด Mana 10, สร้างดาเมจ $ATK \times 2.2$ ให้ `target` และพิมพ์ `"doubleslash"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `MageClass()`
- **Preconditions** - ไม่มี
- **Postconditions** - สร้างออบเจกต์ `MageClass` ใหม่
- **Side Effects** - กำหนดค่าเริ่มต้น Level 1, HP 90, ATK 10, Sp.ATK 25, Mana 100, Def 8, SPD 14, ไม่สวมใส่อุปกรณ์ (`levelUp`: +6 HP, +0.25 ATK, +2.25 Sp.ATK, +5 Mana, +0.5 Def, +0.75 SPD; `normalAttack`: ฟื้น Mana $maxMana / 5 + 20 + level$)

### `Mage.castSpell(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge maxMana / 4$: ลด Mana $maxMana / 4$, สร้างดาเมจ $(Sp.ATK \times 1.5) + (maxMana / 4)$ ให้ `target` และพิมพ์ `"cast spell"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `Mage.armorBreak(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 20$: ลด Mana 20, สร้างดาเมจ $(Sp.ATK \times 1.2) + (target.Def \times 1.5)$ ให้ `target` และพิมพ์ `"armor break"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `PaladinClass()`
- **Preconditions** - ไม่มี
- **Postconditions** - สร้างออบเจกต์ `PaladinClass` ใหม่
- **Side Effects** - กำหนดค่าเริ่มต้น Level 1, HP 160, ATK 16, Sp.ATK 14, Mana 70, Def 20, SPD 9, ไม่สวมใส่อุปกรณ์ (`levelUp`: +13 HP, +1.25 ATK, +1.0 Sp.ATK, +1.75 Mana, +1.75 Def, +0.5 SPD; `normalAttack`: +25 Mana)

### `Paladin.punish(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 20$: ลด Mana 20, สร้างดาเมจ $(ATK \times 1.2) + (Def \times 0.6) + (Sp.ATK \times 0.4)$ ให้ `target` และพิมพ์ `"punish"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `Paladin.heal()`
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 30$: ลด Mana 30, ฟื้นฟู HP เพิ่ม $maxHP / 4$ (ไม่เกิน `maxHP`) และพิมพ์ `"heal"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `SpellbladeClass()`
- **Preconditions** - ไม่มี
- **Postconditions** - สร้างออบเจกต์ `SpellbladeClass` ใหม่
- **Side Effects** - กำหนดค่าเริ่มต้น Level 1, HP 110, ATK 16, Sp.ATK 16, Mana 75, Def 12, SPD 16, ไม่สวมใส่อุปกรณ์ (`levelUp`: +8.5 HP, +1.5 ATK, +1.5 Sp.ATK, +3.5 Mana, +0.75 Def, +1.0 SPD; `normalAttack`: ฟื้น Mana $maxMana / 4 + 30 + level \times 0.5$)

### `Spellblade.enchantBlade()`
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 15$: ลด Mana 15, เพิ่ม ATK และ Sp.ATK อย่างละ 15% และพิมพ์ `"enchant blade"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

### `Spellblade.magicslash(Character target)`
- **Preconditions** - `target != null`
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - หาก $Mana \ge 20$: ลด Mana 20, สร้างดาเมจ $(ATK \times 0.5) + (Sp.ATK \times 0.65) + (\text{Mana หลังหัก} / 3)$ ให้ `target` และพิมพ์ `"magic slash"`; หาก Mana ไม่พอ: พิมพ์ `"Not enough Mana"`

---

## 1.3 กลุ่มเครื่องประดับ (Accessory, Ring, Necklace, AttackRing, MagicNecklace)

### `Accessory.getName()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าชื่อเครื่องประดับ (`String`)
- **Side Effects** - ไม่มี

### `Accessory.getBonusHP()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัส HP ของเครื่องประดับ (`double`)
- **Side Effects** - ไม่มี

### `Accessory.getBonusATK()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัส ATK ของเครื่องประดับ (`double`)
- **Side Effects** - ไม่มี

### `Accessory.getBonusSpATK()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัส Sp.ATK ของเครื่องประดับ (`double`)
- **Side Effects** - ไม่มี

### `Accessory.getBonusMana()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัส Mana ของเครื่องประดับ (`double`)
- **Side Effects** - ไม่มี

### `Accessory.getBonusDef()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัส Def ของเครื่องประดับ (`double`)
- **Side Effects** - ไม่มี

### `Accessory.getBonusSPD()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัส SPD ของเครื่องประดับ (`double`)
- **Side Effects** - ไม่มี

### `Accessory.accStatus()` (default)
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - พิมพ์ชื่อและค่าโบนัสพื้นฐานทั้ง 6 ค่าของเครื่องประดับออกหน้าจอ

### `Ring.getspBonusATK()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัสพิเศษเป็นเปอร์เซ็นต์สำหรับ ATK ของแหวน
- **Side Effects** - ไม่มี

### `Necklace.getspBonusSPATK()`
- **Preconditions** - ไม่มี
- **Postconditions** - คืนค่าโบนัสพิเศษเป็นเปอร์เซ็นต์สำหรับ Sp.ATK ของสร้อยคอ
- **Side Effects** - ไม่มี

### `Ring.accStatus()`
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - พิมพ์ข้อมูลจาก `Accessory.super.accStatus()` พร้อมเพิ่มบรรทัดแสดงเปอร์เซ็นต์โบนัสพิเศษ

### `Necklace.accStatus()`
- **Preconditions** - ไม่มี
- **Postconditions** - ไม่มี (`void`)
- **Side Effects** - พิมพ์ข้อมูลจาก `Accessory.super.accStatus()` พร้อมเพิ่มบรรทัดแสดงเปอร์เซ็นต์โบนัสพิเศษ

### `AttackRing(name, bonusHP, ..., spbonusATK)`
- **Preconditions** - `name != null` และค่าโบนัสทุกช่อง $\ge 0$
- **Postconditions** - สร้างออบเจกต์เครื่องประดับ `AttackRing` ใหม่ที่มีค่าโบนัสตามพารามิเตอร์ที่ระบุ
- **Side Effects** - ไม่มี

### `MagicNecklace(name, bonusHP, ..., spbonusspATK)`
- **Preconditions** - `name != null` และค่าโบนัสทุกช่อง $\ge 0$
- **Postconditions** - สร้างออบเจกต์เครื่องประดับ `MagicNecklace` ใหม่ที่มีค่าโบนัสตามพารามิเตอร์ที่ระบุ
- **Side Effects** - ไม่มี