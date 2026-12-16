package characters;

public final class NotHaveItemException extends Exception {
  private final String characterName;

  public NotHaveItemException(String characterName) {
    this.characterName = characterName;
  }

  @Override
  public String getMessage() {
    return "Character " + characterName + " has not items in list";
  }

}
