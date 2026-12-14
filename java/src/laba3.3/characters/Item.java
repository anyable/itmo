package characters;

public record Item(String title, String place, String descript) {
  public Item {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("Not correct title - null/empty");
    }

    if (place == null || place.isBlank()) {
      throw new IllegalArgumentException("Not correct title - null/empty");
    }

    if (descript == null || descript.isBlank()) {
      throw new IllegalArgumentException("Not correct title - null/empty");
    }
  }
}

