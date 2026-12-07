public interface Accessory {
    String getName();
    double getBonusHP();
    double getBonusATK();
    double getBonusSpATK();
    double getBonusMana();
    double getBonusDef();
    double getBonusSPD();
    default void accStatus() {
        IO.println("=== Accessory Status ===");
        IO.println("Name          : " + getName());
        IO.println("Bonus HP      : " + getBonusHP());
        IO.println("Bonus ATK     : " + getBonusATK());
        IO.println("Bonus Sp.ATK  : " + getBonusSpATK());
        IO.println("Bonus Mana    : " + getBonusMana());
        IO.println("Bonus Def     : " + getBonusDef());
        IO.println("Bonus SPD     : " + getBonusSPD());
    }
}
