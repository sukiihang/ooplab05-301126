public interface Character {
        double getHP();
        double getmaxHP();
        double getATK();
        double getSpATK();
        double getMana();
        double getmaxMana();
        double getDef();
        double getSPD();
        int getLevel();
        boolean getEquip();
        String getAccname();
        void levelUp();
        void equipRing(AttackRing ring);
        void equipNecklace(MagicNecklace necklace);
        void unequipAccessory();
        void normalAttack(Character target);
        void takedmg(double dmg);

        default void charStatus() {
            IO.println("=== Character Status ===");
            IO.println("Level     : " + getLevel());
            IO.println("HP        : " + getHP() + "/" + getmaxHP());
            IO.println("ATK       : " + getATK());
            IO.println("Sp.ATK    : " + getSpATK());
            IO.println("Mana      : " + getMana() + "/" + getmaxMana());
            IO.println("Def       : " + getDef());
            IO.println("SPD       : " + getSPD());
            if(getEquip()){
                IO.println("Equipment : " + getAccname());
            }
        }
    }

