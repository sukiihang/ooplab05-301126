public class MagicNecklace implements Necklace{
    private String name;
    private double bonusHP;
    private double bonusATK;
    private double bonusSPATK;
    private double bonusMana;
    private double bonusDef;
    private double bonusSPD;
    private double spbonusspATK;

    public MagicNecklace(String name, double bonusHP, double bonusATK, double bonusSPATK, double bonusMana, double bonusDef, double bonusSPD, double spbonusspATK) {
        this.name = name;
        this.bonusHP = bonusHP;
        this.bonusATK = bonusATK;
        this.bonusSPATK = bonusSPATK;
        this.bonusMana = bonusMana;
        this.bonusDef = bonusDef;
        this.bonusSPD = bonusSPD;
        this.spbonusspATK = spbonusspATK;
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
    public double getBonusATK() {
        return this.bonusATK;
    }

    @Override
    public double getBonusMana() {
        return this.bonusMana;
    }

    @Override
    public double getBonusSpATK() {
        return this.bonusSPATK;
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
    public double getspBonusSpATK() {
        return this.spbonusspATK;
    }
}

/*
 * MagicNecklace(String name, double bonusHP, double bonusATK, double bonusSPATK, double bonusMana, double bonusDef, double bonusSPD, double spbonusspATK)
 * Preconditions - name != null และค่าโบนัสทุกตัว >= 0
 * Postconditions - สร้างออบเจกต์ MagicNecklace ใหม่พร้อมค่าโบนัสตามพารามิเตอร์ที่ระบุ
 * Side Effects - ไม่มี
 */