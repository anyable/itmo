package utilits;

public final class Utilits {
  private Utilits() {}

  public static void checkNull(Object o, String nameParametrs) {
    if (o == null) {
      throw new IllegalArgumentException("Not correct " + nameParametrs + " does not be null");
    }
  }

}
