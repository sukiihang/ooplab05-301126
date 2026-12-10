public class AttackRing implements Ring{
    private String name;
    private double bonusHP;
    private double bonusATK;
    private double bonusSpATK;
    private double bonusMana;
    private double bonusDef;
    private double bonusSPD;
    private double spbonusATK;

    public AttackRing(String name, double bonusHP, double bonusATK, double bonusSpATK, double bonusMana, double bonusDef, double bonusSPD, double spbonusATK) {
        this.name = name;
        this.bonusHP = bonusHP;
        this.bonusATK = bonusATK;
        this.bonusSpATK = bonusSpATK;
        this.bonusMana = bonusMana;
        this.bonusDef = bonusDef;
        this.bonusSPD = bonusSPD;
        this.spbonusATK = spbonusATK;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public double getBonusHP() {
        return this.bonusHP;
    }

    @Override
    public double getBonusMana() {
        return this.bonusMana;
    }

    @Override
    public double getBonusATK() {
        return this.bonusATK;
    }

    @Override
    public double getBonusSpATK() {
        return this.bonusSpATK;
    }

    @Override
    public double getBonusDef() {
        return this.bonusDef;
    }

    @Override
    public double getBonusSPD() {
        return this.bonusSPD;
    }


    @Override
    public double getspBonusATK() {
        return this.spbonusATK;
    }
}

/*
 * AttackRing(String name, double bonusHP, double bonusATK, double bonusSpATK, double bonusMana, double bonusDef, double bonusSPD, double spbonusATK)
 * Preconditions - name != null และค่าโบนัสทุกตัว >= 0
 * Postconditions - สร้างออบเจกต์ AttackRing ใหม่พร้อมค่าโบนัสตามพารามิเตอร์ที่ระบุ
 * Side Effects - ไม่มี
 */
