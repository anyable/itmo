package ghost;

public record Position(double hight, double distance) {
  //проверка на валидность данных
  public Position {
    if (!Double.isFinite(hight) || !Double.isFinite(distance)) {
      throw new IllegalArgumentException("Coordinate must be finate");
    }
  }

  public Position shifted(double heightDelta, double distanceDelta) {
    return new Position(hight + heightDelta, distance + distanceDelta);
  }

  public double getHight() {
    return hight;
  }

  public double getDistance() {
    return distance;
  }
}