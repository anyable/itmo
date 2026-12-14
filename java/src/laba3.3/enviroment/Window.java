//прочекать
package enviroment;

import java.util.Objects;
import characters.Visibility;
import ghost.Ghost;
import utilits.Utilits;

public final class Window {
  private boolean isOpen;
  private final double viewRange;

/*   private static void checkNull(Object o, String nameParametrs) {
    if (o == null) {
      throw new IllegalArgumentException("Not correct " + nameParametrs + " not be null");
    }
  } */

  public Window(boolean isOpen, double viewRange) {
    if (!Double.isFinite(viewRange) || viewRange <= 0) {
      throw new IllegalArgumentException("View range must be > 0 and be finate");
    }
    this.isOpen = isOpen;
    this.viewRange = viewRange;
  }

  public boolean getIsOpen() {
    return isOpen;
  }

  public double getViewRange() {
    return viewRange;
  }

  public void open() {
    isOpen = true;
  }

  public void close() {
    isOpen = false;
  }

  public boolean canSee(Ghost ghost, NightEnviroment environment) {
    Utilits.checkNull(ghost, "Ghost");
    Utilits.checkNull(environment, "Nighnt Enviroment");

    double visibilityFactor = 0.25 + 0.75 * environment.getVisibility() / 100.0;
    double darknessFactor = 1.0 - 0.35 * environment.getDarkness() / 100.0;
    double effectiveRange = viewRange * visibilityFactor * darknessFactor;
    return ghost.getFly().getPosition().getDistance() <= effectiveRange;
  }

  public boolean canSee(Visibility vis, NightEnviroment env) {
    Utilits.checkNull(vis, "Visitibility");
    Utilits.checkNull(env, "Nighnt Enviroment");

    return ((vis.getVisibility() - env.getDarkness()) > 98 ) ? true : false;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Window that)) return false;
    return isOpen == that.getIsOpen()
      && Double.compare(viewRange, that.getViewRange()) == 0;
  }

  @Override
  public int hashCode() {
    return Objects.hash(isOpen, viewRange);
  }

  @Override
  public String toString() {
    return "Window{isOpen=" + isOpen + ", viewRange=" + viewRange + "}";
  }
}