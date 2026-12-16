package ghost;

import java.util.Objects;
import enviroment.NightEnviroment;
import utilits.Utilits;
import characters.*;
import audio.Sound;

public final class Ghost extends BookCharacter implements FlyAble {
  private final String size;
  private Sound sound;
  private Fly fly;
  private int energy;

  public Ghost(String name, String size, Sound sound, Fly fly, int energy) {
    super(name, Role.VILLAIN, "Vazastan");
    checkEmptyNull(size, "Size");
    Utilits.checkNull(sound, "Sound");
    Utilits.checkNull(fly, "Fly");
    if (energy < 0) {
      throw new IllegalArgumentException("Not correct value energy");
    }

    this.size = size;
    this.sound = sound;
    this.fly = fly;
    this.energy = energy;
  }

  public final String getSize() {
    return size;
  }

  public Sound getSound() {
    return sound;
  }

  public Fly getFly() {
    return fly;
  }

  public int getEnergy() {
    return energy;
  }


  public void setSound(Sound newSound) {
    Utilits.checkNull(newSound, "Sound");
    this.sound = newSound;
  }

  public void setFly(Fly newFly) {
    Utilits.checkNull(newFly, "Fly");
    this.fly = newFly;
  }

  public void setEnergy(int valueEnergy) {
    if (valueEnergy < 0) {
      throw new IllegalArgumentException("Not correct value energy");
    }
    this.energy = valueEnergy;
  }

  public void describeFlight() {
    System.out.println("Ghost " + flightVerb(fly.getType()));
  }

  private String flightVerb(TypeFly type) {
    return switch (type) {
      case CIRCLE -> "to circle in the night";
      case APPROACH -> "approaches the window";
      case RETREAT -> "moves away from the window";
      case ASCEND -> "ascend upward";
      case DESASCEND -> "desascend lower";
      case CULBIT -> "does a small culbit";
      case DRIFT -> "drifts with the wind";
    };
  }

  @Override
  public void fly(TypeFly type, NightEnviroment environment) throws FlightException {
    fly.move(type, environment, this);
    energy -= type.getEnergyCost();
  }

  @Override
  public int chanceCatch(NightEnviroment env) {
    return (energy / 10) * env.getDarkness() / 2 * env.getVisibility() / 3;
  }

  @Override
  public String getNameFlyable() {
    return this.getName();
  }

  @Override
  public int getEnergyFlyable() {
    return this.getEnergy();
  }

  @Override
  public String describe() {
    return getName() + " - Ghost from " + getCity() + ". It scares pupil and children";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Ghost that = (Ghost) o;
    return this.getName().equals(that.getName())
      && this.getRole() == that.getRole()
      && this.getCity().equals(that.getCity())
      && this.sound == that.getSound()
      && this.size.equals(that.getSize())
      && this.fly.equals(that.getFly())
      && this.energy == that.getEnergy();
  }

  @Override
  public int hashCode() {
    return Objects.hash(getName(), sound, size, fly, energy);
  }

  @Override
  public String toString() {
    return "Ghost{name='" + getName() + "', role=" + getRole() + ", city='" + getCity()
      + "', size='" + this.size + "', energy=" + this.energy + ", fly=" + this.fly
      + ", sound=" + this.sound + "}";
  }
}
