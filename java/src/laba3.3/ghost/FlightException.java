package ghost;

public final class FlightException extends Exception {
  private final String ghostName;
  private final TypeFly action;
  private final int currentEnergy;
  private final int requiredEnergy;

  public FlightException(String ghostName, TypeFly action,
    int currentEnergy, int requiredEnergy) {
    this.ghostName = ghostName;
    this.action = action;
    this.currentEnergy = currentEnergy;
    this.requiredEnergy = requiredEnergy;
  }

    @Override
    public String getMessage() {
      return "Ghost - " + ghostName + " has not energy for fly -- "
        + action + ". It has " + currentEnergy
        + " energy, but need " + requiredEnergy + ".";
    }
}
