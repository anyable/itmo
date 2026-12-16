import characters.*;
import enviroment.*;
import audio.*;
import ghost.*;


public final class Main {

  private Main() {}

  public static void main(String[] args) {

    System.out.println("start history");

    Baby baby = new Baby("Malsh", 60, 80);
    FrakenBok frakenBok = new FrakenBok("Fraken Bok", "normal", 70, 50, false);

    Window window = new Window(true, 300);
    NightEnviroment night = new NightEnviroment(20, 70, 80);

    Sound sound = new Sound(Volume.MEDIUM, Mood.SAD,60,true);
    Fly fly = new Fly(TypeFly.CIRCLE, new Position(60, 80));
    Ghost ghost = new Ghost("Small ghost","small", sound, fly, 200);



    if (baby.wantToPlay(frakenBok)) {
      System.out.println(baby.getName() + "хочет поиграть");
      baby.speak("Look at the ghost!", frakenBok);
    } else {
      System.out.println(baby.getName() + " не хочет играть");
    }

    frakenBok.listen(baby);
    if (!frakenBok.getWatching()) {
      frakenBok.ignore(baby);
    }

    

/*     baby.speak("Look at the ghost!", frakenBok);

    frakenBok.listen(baby);
    frakenBok.ignore(baby);


    System.out.println("\nМисс Бок не сводит глаз с окна");

    frakenBok.setView("crazed look");
    frakenBok.watch("without taking your eyes off the window, ", ghost);


    window.close();

    if (window.canSee(ghost, night)) {
      frakenBok.observe(ghost, "follows the mistical flight ");
    }

    System.out.println("\nПризрак начинает кружить в ночи.");

    TypeFly[] flightActions = {
      TypeFly.CIRCLE,
      TypeFly.RETREAT,
      TypeFly.APPROACH,
      TypeFly.ASCEND,
      TypeFly.DESASCEND,
      TypeFly.CULBIT
    };

    for (TypeFly action : flightActions) {
      try {
        ghost.fly(action, night);
        ghost.describeFlight();
      } catch (FlightException e) {
        System.out.println(e.getMessage());
      }
    }

    if (ghost.getSound().getMood() == Mood.SAD
        && ghost.getSound().getIsPlaying()) {
      System.out.println("\nThe sad sounds do not cease for a single moment.");
    }

    System.out.println("\nThe Malsh is checking his things.");

    try {
      baby.getItems();
    } catch (NotHaveItemException e) {
      System.out.println(e.getMessage());
    }

    // Обработка unchecked-исключения
    System.out.println("\nChecking the correctness of window creation.");

    try {
      Window incorrectWindow = new Window(true, -1);
    } catch (IllegalArgumentException e) {
      System.out.println("Failed to create a window with incorrect parameters.");
    }

    System.out.println("\nThe end");
  } */
}


