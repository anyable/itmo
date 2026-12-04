public interface FlyAble {
  void fly(TypeFly typeFly, NightEnviroment env) throws FlightException;

  int chanceCatch(NightEnviroment env);
}