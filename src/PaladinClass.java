public class PaladinClass implements Paladin{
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

    public PaladinClass() {
        this.level = 1;
        this.hp = 160;
        this.maxhp = 160;
        this.atk = 16;
        this.spAtk = 14;
        this.mana = 70;
        this.maxmana = 70;
        this.def = 20;
        this.spd = 9;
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
        this.hp += 13.0;
        this.maxhp += 13.0;
        this.atk += 1.25;
        this.spAtk += 1.0;
        this.mana += 1.75;
        this.maxmana += 1.75;
        this.def += 1.75;
        this.spd += 0.5;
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
        this.mana += 25;
        if(this.mana > this.maxmana){
            this.mana = this.maxmana;
        }
        target.takedmg(damage);
        IO.println("attack");

    }

    @Override
    public void punish(Character target) {
        if(this.mana < 20){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 20;
        double damage = (getATK() * 1.2) + (getDef()*0.6) + (getSpATK()*0.4);
        target.takedmg(damage);
        IO.println("punish");
    }

    @Override
    public void heal() {
        if(this.mana < 30){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 30;
        this.hp += this.maxhp/4;
        if(this.hp > this.maxhp){
            this.hp = this.maxhp;
        }
        IO.println("heal");
    }
}

/*
 * PaladinClass()
 * Preconditions - ไม่มี
 * Postconditions - สร้างออบเจกต์ PaladinClass ใหม่
 * Side Effects - กำหนดค่าเริ่มต้น Level 1, HP 160, ATK 16, Sp.ATK 14, Mana 70, Def 20, SPD 9 และไม่สวมใส่อุปกรณ์
 */
