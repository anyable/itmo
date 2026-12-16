package tests;

import static org.junit.jupiter.api.Assertions.*;

import audio.Mood;
import audio.Sound;
import audio.Volume;
import enviroment.NightEnviroment;
import enviroment.Window;
import ghost.FlightException;
import ghost.Fly;
import ghost.Ghost;
import ghost.Position;
import ghost.TypeFly;
import org.junit.jupiter.api.Test;

class GhostFlightTest {
  @Test
  void shiftingPositionReturnsNewCoordinates() {
    Position start = new Position(60, 80);

    assertEquals(new Position(65, 70), start.shifted(5, -10));
    assertEquals(new Position(60, 80), start);
  }

  @Test
  void positionRejectsNonFiniteCoordinates() {
    assertAll(
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Position(Double.NaN, 0)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Position(0, Double.POSITIVE_INFINITY))
    );
  }

  @Test
  void successfulFlightMovesGhostAndConsumesEnergy() throws FlightException {
    Ghost ghost = createGhost(new Position(60, 80), 100);

    ghost.fly(TypeFly.APPROACH, new NightEnviroment(0, 0, 0));

    assertEquals(new Position(60, 60), ghost.getFly().getPosition());
    assertEquals(70, ghost.getEnergy());
    assertEquals(TypeFly.APPROACH, ghost.getFly().getType());
  }

  @Test
  void flightWithoutEnoughEnergyChangesNothing() {
    Ghost ghost = createGhost(new Position(60, 80), 29);
    Position start = ghost.getFly().getPosition();

    FlightException exception = assertThrows(FlightException.class,
      () -> ghost.fly(TypeFly.APPROACH, new NightEnviroment(0, 0, 0)));

    assertEquals(start, ghost.getFly().getPosition());
    assertEquals(29, ghost.getEnergy());
    assertTrue(exception.getMessage().contains("has not energy for fly"));
  }

  @Test
  void windowSeesGhostOnlyWithinEffectiveRange() {
    Window window = new Window(true, 100);
    NightEnviroment clearNight = new NightEnviroment(0, 100, 0);

    assertTrue(window.canSee(createGhost(new Position(10, 100), 50), clearNight));
    assertFalse(window.canSee(createGhost(new Position(10, 100.01), 50), clearNight));
  }

  private static Ghost createGhost(Position position, int energy) {
    Sound sound = new Sound(Volume.MEDIUM, Mood.CALM, 10, false);
    Fly fly = new Fly(TypeFly.CIRCLE, position);

    return new Ghost("Test ghost", "small", sound, fly, energy);
  }

  @Test
  void ghostSettersAndCatchChanceAreValidated() {
    Ghost ghost = createGhost(new Position(10, 20), 60);
    ghost.setEnergy(40);
    assertEquals(40, ghost.getEnergy());
    assertTrue(ghost.chanceCatch(new NightEnviroment(0, 100, 0)) >= 0);
    assertThrows(IllegalArgumentException.class, () -> ghost.setEnergy(-1));
    assertThrows(IllegalArgumentException.class, () -> ghost.setSound(null));
    assertThrows(IllegalArgumentException.class, () -> ghost.setFly(null));
  }

  @Test
  void allFlightKindsUpdatePosition() throws Exception {
    Ghost ghost = createGhost(new Position(60, 80), 500);
    NightEnviroment environment = new NightEnviroment(10, 50, 40);
    for (TypeFly action : TypeFly.values()) {
      Position before = ghost.getFly().getPosition();
      ghost.fly(action, environment);
      assertEquals(action, ghost.getFly().getType());
      if (action != TypeFly.DRIFT || environment.getWindStrenght() > 0) {
        assertNotEquals(before, ghost.getFly().getPosition());
      }
    }
  }

  @Test
  void personCanCatchGhostDependingOnConditions() {
    Ghost ghost = createGhost(new Position(10, 20), 30);
    characters.Baby baby = new characters.Baby("Baby", 20, 60);
    assertTrue(baby.canCatchFly(ghost, new NightEnviroment(0, 100, 100)));
    assertThrows(IllegalArgumentException.class,
      () -> baby.canCatchFly(null, new NightEnviroment(0, 0, 0)));
  }
}
