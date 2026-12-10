public class MageClass implements Mage{
    private double hp;
    private double maxhp;
    private double atk;
    private double spAtk;
    private double mana;
    private double maxmana;
    private double def;
    private double spd;
    private int level;
    private Ring equippedRing;
    private Necklace equippedNecklace;

    public MageClass() {
        this.level = 1;
        this.hp = 90;
        this.maxhp = 90;
        this.atk = 10;
        this.spAtk = 25;
        this.mana = 100;
        this.maxmana = 100;
        this.def = 8;
        this.spd = 14;
        this.equippedRing = null;
        this.equippedNecklace = null;
    }

    @Override
    public double getHP() {
        return this.hp;
    }

    @Override
    public double getmaxHP() {
        return this.maxhp;
    }

    @Override
    public double getATK() {
        return this.atk;
    }

    @Override
    public double getSpATK() {
        return this.spAtk;
    }

    @Override
    public double getDef() {
        return this.def;
    }

    @Override
    public double getMana() {
        return this.mana;
    }

    @Override
    public double getmaxMana() {
        return this.maxmana;
    }

    @Override
    public double getSPD() {
        return this.spd;
    }

    @Override
    public int getLevel() {
        return this.level;
    }

    @Override
    public boolean getEquip() {
        if(this.equippedRing == null && this.equippedNecklace == null){
            return false;
        }
        return true;
    }

    @Override
    public String getAccname() {
        if(this.equippedRing != null){
            return equippedRing.getName();
        } else if (this.equippedNecklace != null) {
            return equippedNecklace.getName();
        }
        return "None";
    }

    @Override
    public void levelUp() {
        this.level++;
        this.hp += 6.0;
        this.maxhp += 6.0;
        this.atk += 0.25;
        this.spAtk += 2.25;
        this.mana += 5.0;
        this.maxmana += 5.0;
        this.def += 0.5;
        this.spd += 0.75;
    }

    @Override
    public void equipRing(AttackRing ring) {
        if(this.equippedNecklace == null && this.equippedRing == null){
            equippedRing = ring;
            this.hp += equippedRing.getBonusHP();
            this.maxhp += equippedRing.getBonusHP();
            this.atk += equippedRing.getBonusATK();
            this.spAtk += equippedRing.getBonusSpATK();
            this.def += equippedRing.getBonusDef();
            this.mana += equippedRing.getBonusMana();
            this.maxmana += equippedRing.getBonusMana();
            this.spd += equippedRing.getBonusSPD();
            this.atk += (equippedRing.getspBonusATK()/100)*this.atk;
        }
    }

    @Override
    public void equipNecklace(MagicNecklace necklace) {
        if(this.equippedRing == null && this.equippedNecklace == null){
            equippedNecklace = necklace;
            this.hp += equippedNecklace.getBonusHP();
            this.maxhp += equippedNecklace.getBonusHP();
            this.atk += equippedNecklace.getBonusATK();
            this.spAtk += equippedNecklace.getBonusSpATK();
            this.def += equippedNecklace.getBonusDef();
            this.mana += equippedNecklace.getBonusMana();
            this.maxmana += equippedNecklace.getBonusMana();
            this.spd += equippedNecklace.getBonusSPD();
            this.spAtk += (equippedNecklace.getspBonusSpATK()/100)*this.spAtk;
        }
    }

    @Override
    public void unequipAccessory() {
        if(equippedRing != null){
            this.atk = this.atk/(1+(equippedRing.getspBonusATK()/100));
            this.hp -= equippedRing.getBonusHP();
            this.maxhp -= equippedRing.getBonusHP();
            this.atk -= equippedRing.getBonusATK();
            this.spAtk -= equippedRing.getBonusSpATK();
            this.def -= equippedRing.getBonusDef();
            this.mana -= equippedRing.getBonusMana();
            this.maxmana -= equippedRing.getBonusMana();
            this.spd -= equippedRing.getBonusSPD();
            this.equippedRing = null;
        }else if(equippedNecklace != null){
            this.spAtk = this.spAtk/(1+(equippedNecklace.getspBonusSpATK()/100));
            this.hp -= equippedNecklace.getBonusHP();
            this.maxhp -= equippedNecklace.getBonusHP();
            this.atk -= equippedNecklace.getBonusATK();
            this.spAtk -= equippedNecklace.getBonusSpATK();
            this.def -= equippedNecklace.getBonusDef();
            this.mana -= equippedNecklace.getBonusMana();
            this.maxmana -= equippedNecklace.getBonusMana();
            this.spd -= equippedNecklace.getBonusSPD();
            this.equippedNecklace = null;
        }
    }

    @Override
    public void takedmg(double dmg) {
        if(dmg > this.def*0.5){
            this.hp = this.hp - (dmg-(this.def*0.5));
        }        if(this.hp < 0) {
            this.hp = 0;
        }
    }

    @Override
    public void normalAttack(Character target) {
        double damage = this.atk;
        this.mana += (this.maxmana/5) + 20 + this.level;
        if(this.mana > this.maxmana){
            this.mana = this.maxmana;
        }
        target.takedmg(damage);
        IO.println("attack");

    }

    @Override
    public void castSpell(Character target) {
        if(this.mana < (this.maxmana/4)){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= (this.maxmana/4);
        double damage = (getSpATK() * 1.5) + (this.maxmana/4);
        target.takedmg(damage);
        IO.println("cast spell");
    }

    @Override
    public void armorBreak(Character target) {
        if(this.mana < 20){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 20;
        double damage = (getSpATK() * 1.2) + (target.getDef()*1.5);
        target.takedmg(damage);
        IO.println("armor break");
    }
}

/*
 * MageClass()
 * Preconditions - ไม่มี
 * Postconditions - สร้างออบเจกต์ MageClass ใหม่
 * Side Effects - กำหนดค่าเริ่มต้น Level 1, HP 90, ATK 10, Sp.ATK 25, Mana 100, Def 8, SPD 14 และไม่สวมใส่อุปกรณ์
 */