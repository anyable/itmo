import characters.*;
import enviroment.*;
import audio.*;
import ghost.*;
import java.util.ArrayList;


public final class Main {

  private Main() {}

  public static void main(String[] args) {

    System.out.println("start history");

    Baby baby = new Baby("Malsh", 60, 80);
    FrakenBok frakenBok = new FrakenBok("Fraken Bok", "normal", 70, 50, false);

    Window window = null;

    try {
      window = new Window(true, 300);
    } catch (IllegalArgumentException e) {
      System.out.println("Create not correct window: " + e.getMessage());
    }

    NightEnviroment night = new NightEnviroment(20, 70, 80);

    Sound sound = new Sound(Volume.MEDIUM, Mood.SAD,60,true);
    Fly fly = new Fly(TypeFly.CIRCLE, new Position(60, 80));
    Ghost ghost = new Ghost("Small ghost","small", sound, fly, 200);


    System.out.println("Малыш замечает движение за окном.");
    baby.listen(frakenBok);
    if (baby.wantToPlay(frakenBok)) {
      baby.speak("Посмотри на привидение!", frakenBok);
      frakenBok.listen(baby);
    } else {
      System.out.println(baby.getName() + " пока не решается заговорить.");
    }

    if (!frakenBok.getWatching()) {
      frakenBok.ignore(baby);
      frakenBok.setView("безумный, неподвижный взгляд");
      frakenBok.setWatching();
    }
    frakenBok.watch("не отрывая глаз от окна,", ghost);

    if (!window.getIsOpen()) {
      window.open();
    }
    if (window.canSee(ghost, night)) {
      frakenBok.observe(ghost, "за полётом ");
    } else {
      System.out.println("Ночная темнота скрывает привидение; Фрекен Бок всматривается.");
      night.setVisibility(25);
      night.setDarkness(-15);
      frakenBok.observe(ghost, "пытается разглядеть ");
    }

    TypeFly[] flightActions = {
      TypeFly.CIRCLE, TypeFly.RETREAT, TypeFly.APPROACH,
      TypeFly.ASCEND, TypeFly.DESASCEND, TypeFly.CULBIT
    };
    for (TypeFly action : flightActions) {
      try {
        ghost.fly(action, night);
        ghost.describeFlight();
        if (action == TypeFly.RETREAT) {
          night.setWindStrenght(5);
        }
      } catch (FlightException e) {
        System.out.println(e.getMessage());
        ghost.setEnergy(Math.min(1000, ghost.getEnergy() + 20));
        System.out.println("Привидение собирается с силами.");
      }
    }

    if (ghost.getSound().getIsPlaying()) {
      System.out.print(ghost.getSound().getMood() + " звуки ");
      if (ghost.getSound().getDuration() > 30) {
        System.out.println("не смолкают ни на мгновение.");
      } else {
        System.out.println("скоро закочатся");
      }
      System.out.println("Громкость: " + ghost.getSound().getVolume()
        + ", настроение мелодии: " + ghost.getSound().getMood() + ".");
    }

    try {
      ArrayList< Item > babyItems = baby.getItems();
    } catch (NotHaveItemException e) {
      System.out.println(e.getMessage() + ". Малыш проверяет пустые карманы.");
    }

    System.out.println("the end history");
  }
}


