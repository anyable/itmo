package enviroment;

import java.util.Objects;

public final class NightEnviroment {
  private int windStrength;
  private int visibility;
  private int darkness;

  private static void checkValidInt(int value, String nameParametrs) {
    if (value < 0 || value > 200) {
      throw new IllegalArgumentException("Not correct value of " + nameParametrs);
    }
  }

  public NightEnviroment(int windStrength, int visibility, int darkness) {
    checkValidInt(windStrength, "Wind Strenght");
    checkValidInt(visibility, "Visibility");
    checkValidInt(darkness, "Darkness");
    this.windStrength = windStrength; //сила ветра
    this.visibility = visibility; //видимость
    this.darkness = darkness; //темнота
  }

  public int getWindStrenght() {
    return windStrength;
  }

  public int getVisibility() {
    return visibility;
  }

  public int getDarkness() {
    return darkness;
  }

  public void setWindStrenght(int value) {
    if (this.windStrength + value < 0) {
      this.windStrength = 0;
    } else {
      this.windStrength += value;
    }
  }

  public void setVisibility(int value) {
    if (this.visibility + value < 0) {
      this.visibility = 0;
    } else {
      this.visibility += value;
    }
  }

  public void setDarkness(int value) {
    if (this.darkness + value < 0) {
      this.darkness = 0;
    } else {
      this.darkness += value;
    }
  }

  public void setNight(int windStrength, int visibility, int darkness) {
    this.setWindStrenght(windStrength);
    this.setVisibility(visibility);
    this.setDarkness(darkness);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof NightEnviroment that)) return false;
    return this.windStrength == that.getWindStrenght()
      && this.visibility == that.getVisibility()
      && this.darkness == that.getDarkness();
  }

  @Override
  public int hashCode() {
    return Objects.hash(windStrength, visibility, darkness);
  }

  @Override
  public String toString() {
    return "NightEnvironment{windStrength=" + windStrength
      + ", visibility=" + visibility + ", darkness=" + darkness + "}";
  }
}
