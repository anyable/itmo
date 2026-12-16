package characters;

import java.lang.Math;
import java.util.Objects;

public final class Baby extends Person implements Visibility{
  private int curiosity;
  private int voicePower;

  public Baby(String name, int curiosity, int voicePower) {
    super(name, Role.PACEFUL, "Stockgolm", 7, Gender.MAN, "scholl child");
      if (voicePower < 0) {
        throw new IllegalArgumentException("Voice power does not be negative");
      }
      this.curiosity = curiosity;
      this.voicePower = voicePower;
  }

  public int getCuriosity() {
    return curiosity;
  }

  public int getVoicePower() {
    return voicePower;
  }

  public boolean wantToPlay(Person person) {
    return (curiosity > 43) ? true : false;
  }

  public void setCuriosity(int value) {
    this.curiosity = value;
  }

  public void changeVoicePower(int value) {
    if (this.voicePower + value <  0) {
      throw new IllegalArgumentException("Not correct value for set voice");
    }
    else {
      this.voicePower += value;
    }
  }

  //?????????????????????????????????????????????????????????????????????????????
  @Override
  public int getVisibility() {
    return getCuriosity() * 11;
  }

  @Override
  public String describe() {
    return getName() + " - Baby, he is curiosity and love playing. He is " + getAge() + "\n";
  }


  @Override
  public void listen(Person speaker) {
    this.curiosity += 23;
    System.out.println(getName() + " listen " + speaker.getName());
  }

  @Override
  public void watch(BookCharacter target) {
    System.out.println(getName() + " watch on " + target.getName());
  }

  public void watch(String kindLook, BookCharacter character) {
    System.out.println(getName() + " " + kindLook + " watch on " + character.getName());
  }

  @Override
  public void speak(String phrase, Person listener) {
    if (this.voicePower > 40) {
      System.out.println(getName() + " speak " + listener.getName() + " " + phrase);
    }
    else {
      /////
      System.out.println(getName() + " does not speak " + listener + " what, " + phrase);
    }
  }

  @Override
  public void speak(String phrase) {
    System.out.println(getName() + " say " + phrase);
  }

  @Override
  public void observe(BookCharacter character, String descript) {
    if (this.curiosity > 17) {
      System.out.println(getName() + " observe " + descript + character.getName());
    } else {
      System.out.println(getName() + " doesn not observe over " + character.getName());
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Baby baby = (Baby) o;
    return super.equals(baby) && this.curiosity == baby.getCuriosity()
      && this.voicePower == baby.getVoicePower();
  }

  @Override
  public int hashCode() {
    return Objects.hash(getName(), curiosity, voicePower);
  }

  @Override
  public String toString() {
    return "Baby{" + "name=" + getName() + ", role=" + getRole()
      + ", city=" + getCity() + ", age= " + getAge() + ", gender= " + getGender()
      + ", occupation= " + getOccupation() + ", curiosity=" + this.curiosity
      + ", voicePower=" + this.voicePower + "}";
  }
}
