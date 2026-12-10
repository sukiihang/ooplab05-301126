public class SpellbladeClass implements Spellblade{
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

    public SpellbladeClass() {
        this.level = 1;
        this.hp = 110;
        this.maxhp = 110;
        this.atk = 16;
        this.spAtk = 16;
        this.mana = 75;
        this.maxmana = 75;
        this.def = 12;
        this.spd = 16;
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
        this.hp += 8.5;
        this.maxhp += 8.5;
        this.atk += 1.5;
        this.spAtk += 1.5;
        this.mana += 3.5;
        this.maxmana += 3.5;
        this.def += 0.75;
        this.spd += 1.0;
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
        this.mana += (this.maxmana/4) + 30 + level*0.5;
        if(this.mana > this.maxmana){
            this.mana = this.maxmana;
        }
        target.takedmg(damage);
        IO.println("attack");
    }

    @Override
    public void enchantBlade() {
        if(this.mana < 15){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 15;
        this.atk = this.atk*1.15;
        this.spAtk = this.spAtk*1.15;
        IO.println("enchant blade");
    }

    @Override
    public void magicSlash(Character target) {
        if(this.mana < 20){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 20;
        double damage = (getATK() * 0.5) + (getSpATK() * 0.65) + (this.mana/3);
        target.takedmg(damage);
        IO.println("magic slash");
    }
}

/*
 * SpellbladeClass()
 * Preconditions - ไม่มี
 * Postconditions - สร้างออบเจกต์ SpellbladeClass ใหม่
 * Side Effects - กำหนดค่าเริ่มต้น Level 1, HP 110, ATK 16, Sp.ATK 16, Mana 75, Def 12, SPD 16 และไม่สวมใส่อุปกรณ์
 */