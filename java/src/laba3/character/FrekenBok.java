//реализация performAction()
package character;
import java.util.Objects;

import utils.Action;

public final class FrekenBok extends Person {
  public FrekenBok() {
    super("Fraken Bok", Mood.HAPPY, Location.HOUSE, Condition.ACTIVE ,54, Gender.WOMAN);
  } //просто дефолтная

  public FrekenBok(String name, Mood mood, Location location,
    Condition condition, int age, Gender gender) {
      super(name, mood, location, condition, age, gender);
      validAction.add(Action.SPEAK);
      validAction.add(Action.MOVE);
      validAction.add(Action.IGNORE);
      validAction.add(Action.MONITOR);
    }


  @Override
  public void performAction(Action action) {
    super.performAction(action);

    switch(action) {
      case SPEAK :
        speak("                                     ");
        break;
      case MOVE:

      case IGNORE:

      case MONITOR:
    }
  }

  @Override
  public boolean equals(Object obj) {
    //одинаковость
    if (this == obj) {
      return true;
    }

    //тип
    if (obj == null || !(obj instanceof FrekenBok tmp)) {
      return false;
    }

    return getName().equals(tmp.getName())
     && getAge() == tmp.getAge()
     && getGender() == tmp.getGender();
  }

  @Override
  public int hashCode() {
    return Objects.hash(getName(), getAge(), getGender());
  }

  @Override
  public String toString() {
    return "FrakenBok{" +
    "name='" + getName() + '\'' +
    ", mood=" + getMood() +
    ", location=" + getLocation() +
    ", condition=" + getCondition() +
    ", age=" + getAge() +
    ", gender=" + getGender() +
    '}';
  }

}
