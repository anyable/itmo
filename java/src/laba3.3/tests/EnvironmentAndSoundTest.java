package tests;

import static org.junit.jupiter.api.Assertions.*;

import audio.Mood;
import audio.Sound;
import audio.Volume;
import characters.Baby;
import enviroment.NightEnviroment;
import enviroment.Window;
import org.junit.jupiter.api.Test;

class EnvironmentAndSoundTest {
  @Test
  void environmentRejectsValuesOutsideAllowedRange() {
    assertAll(
      () -> assertThrows(IllegalArgumentException.class,
        () -> new NightEnviroment(-1, 50, 50)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new NightEnviroment(50, 201, 50)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new NightEnviroment(50, 50, 201))
    );
  }

  @Test
  void environmentChangesValuesWithoutGoingBelowZero() {
    NightEnviroment environment = new NightEnviroment(3, 10, 20);

    environment.setWindStrenght(-5);
    environment.setVisibility(5);
    environment.setDarkness(-25);

    assertEquals(0, environment.getWindStrenght());
    assertEquals(15, environment.getVisibility());
    assertEquals(0, environment.getDarkness());
  }

  @Test
  void windowCanBeOpenedAndClosed() {
    Window window = new Window(false, 50);

    window.open();
    assertTrue(window.getIsOpen());

    window.close();
    assertFalse(window.getIsOpen());
  }

  @Test
  void windowRejectsInvalidViewRange() {
    assertAll(
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Window(true, 0)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Window(true, -1)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Window(true, Double.NaN))
    );
  }

  @Test
  void visibilityMustBeGreaterThanDarknessPlusNinetyEight() {
    Window window = new Window(true, 100);
    NightEnviroment environment = new NightEnviroment(0, 100, 12);

    assertFalse(window.canSee(new Baby("At threshold", 10, 60), environment));
    assertTrue(window.canSee(new Baby("Above threshold", 11, 60), environment));
  }

  @Test
  void soundValidatesMoodVolumeAndDuration() {
    Sound sound = new Sound(Volume.MEDIUM, Mood.SAD, 0, true);

    assertEquals(Volume.MEDIUM, sound.getVolume());
    assertEquals(Mood.SAD, sound.getMood());
    assertEquals(0, sound.duration());
    assertTrue(sound.getIsPlaying());

    assertAll(
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Sound(null, Mood.SAD, 1, true)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Sound(Volume.MEDIUM, null, 1, true)),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Sound(Volume.MEDIUM, Mood.SAD, -1, true))
    );
  }
}
