public class Ghost extends BookCharacter implements FlyAction{
  private Flight flight;
  private Size size;
  private String city;
  private int highFly;
  private Volume sound;
}

enum Flight {
  CIRCLE, CULBIT, DEFOLT, AWAY, NEAR;
}

enum Volume {
  LOUD, QUIET, MEDIUM;
}