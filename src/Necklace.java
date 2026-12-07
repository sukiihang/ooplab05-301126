public interface Necklace extends Accessory {
    double getspBonusSpATK();
    @Override
    default void accStatus() {
        Accessory.super.accStatus();
        IO.println("SpBonus Sp.ATK: " + getspBonusSpATK() + "%");
    }
}