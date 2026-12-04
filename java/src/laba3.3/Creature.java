public abstract class Creature extends BookCharacter{
  private final boolean canFly;

  protected Creature(String name, Role role, String city, boolean canFly) {
    super(name, role ,city);
    this.canFly = canFly;
  }

  public final boolean getCanFly() {
    return canFly;
  }
}