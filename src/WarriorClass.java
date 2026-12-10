public class WarriorClass implements Warrior{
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

    public WarriorClass() {
        this.level = 1;
        this.hp = 150;
        this.maxhp = 150;
        this.atk = 25;
        this.spAtk = 5;
        this.mana = 40;
        this.maxmana = 40;
        this.def = 20;
        this.spd = 10;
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
        this.hp += 12.0;
        this.maxhp += 12.0;
        this.atk += 2.0;
        this.spAtk += 0.5;
        this.mana += 2.0;
        this.maxmana += 2.0;
        this.def += 1.25;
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
        }
        if(this.hp < 0) {
            this.hp = 0;
        }
    }

    @Override
    public void normalAttack(Character target) {
        double damage = this.atk;
        this.mana += 15;
        if(this.mana > this.maxmana){
            this.mana = this.maxmana;
        }
        target.takedmg(damage);
        IO.println("attack");
    }

    @Override
    public void heavySlash(Character target) {
        if(this.mana < 8){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 8;
        double damage = getATK() * 1.8;
        target.takedmg(damage);
        IO.println("heavy slash");
    }

    @Override
    public void buff() {
        if(this.mana < 10){
            IO.println("Not enough Mana");
            return;
        }
        this.mana -= 10;
        this.atk = this.atk*1.2;
        this.def = this.def*1.2;
        IO.println("buff");
    }
}

/*
 * quickStrike(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 6 จะลด Mana 6, สร้างดาเมจ (ATK * 1.1) + SPD ให้ target และพิมพ์ "quickStrike" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 *
 * doubleslash(Character target)
 * Preconditions - target != null
 * Postconditions - ไม่มี (void)
 * Side Effects - หาก Mana >= 10 จะลด Mana 10, สร้างดาเมจ ATK * 2.2 ให้ target และพิมพ์ "doubleslash" (หาก Mana ไม่พอจะพิมพ์ "Not enough Mana")
 */