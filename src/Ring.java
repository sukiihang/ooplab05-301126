public interface Ring extends Accessory{
    double getspBonusATK();
    @Override
    default void accStatus() {
        Accessory.super.accStatus();
        IO.println("SpBonus  ATK  : " + getspBonusATK() + "%");
    }
}
