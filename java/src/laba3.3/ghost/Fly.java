//прочекать
package ghost;

import java.util.Objects;
import enviroment.NightEnviroment;
import utilits.Utilits;

public final class Fly {
  private TypeFly type;
  private Position position;

/*   private static void checkNull(Object o, String nameParamets) {
    if (o == null) {
      throw new IllegalArgumentException(nameParamets + " not be null");
    }
  } */

  public Fly(TypeFly type, Position position) {
    Utilits.checkNull(type, "Type fly");
    Utilits.checkNull(position, "Position");
    this.type = type;
    this.position = position;
  }

  public TypeFly getType() {
    return type;
  }

  public Position getPosition() {
    return position;
  }


  public void move(TypeFly newType, NightEnviroment environment,
    Ghost ghost) throws FlightException {
      //проверка на валидность данных
      Utilits.checkNull(newType, "Type fly");
      Utilits.checkNull(environment, "Night Enviroment");
      Utilits.checkNull(ghost.getName(), "Ghost name");

      //необходимая энергия для этого полета
      int requiredEnergy = newType.getEnergyCost();
      if (ghost.getEnergy() < requiredEnergy) {
        throw new FlightException(ghost.getName(), newType, ghost.getEnergy(), requiredEnergy);
      }


      double step = 20 + environment.getDarkness() / 20 +
        environment.getVisibility() / 20 + environment.getWindStrenght() / 20;
      Position nextPosition;

      switch (newType) {
        case APPROACH -> nextPosition = position.shifted(0, -step);
        case RETREAT -> nextPosition = position.shifted(0, step);
        case ASCEND -> nextPosition = position.shifted(step, 0);
        case DESASCEND -> nextPosition = position.shifted(-step, 0);

        case CULBIT -> {
          double direction = position.getDistance() < 50 ? -step : step;
          nextPosition = position.shifted(step, direction);
        }
        case CIRCLE -> {
          double heightDirection = position.getHight() < 50 ? step : -step;
          double distanceDirection = position.getDistance() < 50 ? step : -step;
          nextPosition = position.shifted(heightDirection, distanceDirection);
        }
        case DRIFT -> {
          double windShift = environment.getWindStrenght() / 10.0;
          nextPosition = position.shifted(windShift / 3.0, windShift);
        }
        default -> throw new IllegalStateException("Not correct type fly " + newType);
      }

      position = nextPosition;
      type = newType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Fly that)) return false;
    return type == that.getType() && position.equals(that.getPosition());
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, position);
  }

  @Override
  public String toString() {
    return "Fly{type=" + type + ", position=" + position + "}";
  }
}