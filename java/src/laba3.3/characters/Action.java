package characters;

public interface Action {
  void listen(Person speaker);

  void watch(BookCharacter character);

  void watch(String kindLook, BookCharacter character);

  void speak(String phrase, Person listener);

  void speak(String phrase);

  void observe(BookCharacter character, String descript);
}
