package character;
import java.util.Objects;

import utils.Action;
import utils.InvalidActionException;

public final class Baby extends Person {

  //обычный малыш
  public Baby() {
    super("Malsh", Mood.HAPPY, Location.HOUSE, Condition.ACTIVE ,8, Gender.MAN);
  }

  //необычный малыш
  public Baby(String name, Mood mood, Location location,
    Condition condition, int age, Gender gender) {
      super(name, mood, location, condition, age, gender);
      validAction.add(Action.MOVE);
      validAction.add(Action.SPEAK);
      validAction.add(Action.SLEEP);
      validAction.add(Action.HIDE);
    }

  @Override //исполнение действия
  public void performAction(Action action) throws InvalidActionException {

  }

  @Override
  public boolean equals(Object obj) {

    //одинаковость
    if (this == obj) {
      return true;
    }

    //тип
    if (obj == null || !(obj instanceof Baby tmp)) {
      return false;
    }
    //понять почему не видит поля хотя мы внутри класса
    //а я поняла так как это поля в BookCharacter типо или что
    //подумать над правильностью этого переопределения по сути надо все поля проверять
    //чтобы выполнялись 5 свойств но ПОДУМАТТЬЬЬЬЬЬЬЬЬЬЬЬЬЬ
    return getName().equals(tmp.getName())
     && getAge() == tmp.getAge()
     && getGender() == tmp.getGender();

  }

  @Override
  public int hashCode() {
    //то же самое подумать над сравнением
    return Objects.hash(getName(), getAge(), getGender());
  }

  @Override
  public String toString() {
    return "Baby{" +
    "name='" + getName() + '\'' +
    ", mood=" + getMood() +
    ", location=" + getLocation() +
    ", condition=" + getCondition() +
    ", age=" + getAge() +
    ", gender=" + getGender() +
    '}';
  }

}