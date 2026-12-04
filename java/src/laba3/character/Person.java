package character;

public abstract class Person extends BookCharacter {
  private final int age;
  private final Gender gender;

  protected Person(String name, Mood mood, Location location,
    Condition condition, int age, Gender gender) {
      if (age < 0) {
        throw new IllegalArgumentException("Not correct age\n");
      }
      super(name, mood, location, condition);
      this.age = age;
      this.gender = gender;
    }

  public int getAge() {
    return age;
  }
  public Gender getGender() {
    return gender;
  }

  public void speak(String s) {
    System.out.println(s);
  }
}

enum Gender {
  MAN, WOMAN;
}