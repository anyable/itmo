package ghost;

public enum TypeFly {
  CIRCLE(10), //по кругу
  APPROACH(30), //приближение
  RETREAT(13), //отдаление
  ASCEND(15), //вверх
  DESASCEND(1), //вниз
  CULBIT(56), //кульбит
  DRIFT(0); //дрифт

  private final int energyCost;

  TypeFly(int energyCost) {
    this.energyCost = energyCost;
  }

  public final int getEnergyCost() {
    return energyCost;
  }
}
