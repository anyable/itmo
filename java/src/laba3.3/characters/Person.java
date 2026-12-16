package characters;

import java.util.Objects;
import ghost.FlyAble;
import enviroment.NightEnviroment;

public abstract class Person extends BookCharacter implements Action {
  private final int age;
  private final Gender gender;
  private final String occupation;

  public abstract String describe();
  //просто прописанный контракт
  public abstract void listen(Person speaker);

  public abstract void watch(BookCharacter target);

  public abstract void watch(String kindLook, BookCharacter character);

  public abstract void speak(String phrase, Person listener);

  public abstract void speak(String phrase);

  public abstract void observe(BookCharacter character, String event);

  //не хочу чтобы другие могли извне создавать людей, только определенных
  protected Person(String name, Role role, String city, int age,
    Gender gender, String occupation) {
      super(name, role, city);
      if (age < 0 || age > 150) {
        throw new IllegalArgumentException("Not correct age");
      }

      if (gender == null) {
        throw new IllegalArgumentException("Not correct gender, gender does not be null");
      }

      checkEmptyNull(occupation, "occupation");

      this.age = age;
      this.gender = gender;
      this.occupation = occupation;
  }

  public final int getAge() {
    return age;
  }

  public final Gender getGender() {
    return gender;
  }

  public final String getOccupation() {
    return occupation;
  }

  public boolean canCatchFly(FlyAble s, NightEnviroment env) {
    if (s == null || env == null) {
      throw new IllegalArgumentException("Not correct argument");
    }
    return (s.chanceCatch(env) > 300)? true : false;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
        return true;
    }
    if (!(o instanceof Person)) {
        return false;
    }
    Person that = (Person) o;
    return this.getName().equals(that.getName())
      && this.getRole() == that.getRole()
      && this.getCity().equals(that.getCity())
      && this.age == that.getAge()
      && this.gender == that.getGender()
      && this.occupation.equals(that.getOccupation());
  }

  @Override
  public int hashCode() {
    return Objects.hash(getName(), getRole(), getCity(),
      age, gender, occupation);
  }

  @Override
  public String toString() {
    return "Person{" + "name=" + getName() + ", role=" + getRole()
      + ", city=" + getCity() + ", age= " + age + ", gender= " + gender +
      ", occupation= " + occupation + "}";
  }

}
