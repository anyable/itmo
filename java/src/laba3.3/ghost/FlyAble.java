package ghost;

import enviroment.NightEnviroment;

public interface FlyAble {
  void fly(TypeFly typeFly, NightEnviroment env) throws FlightException;

  int chanceCatch(NightEnviroment env);

  String getNameFlyable();
  int getEnergyFlyable();
}
