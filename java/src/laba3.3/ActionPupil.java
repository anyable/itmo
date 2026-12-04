public interface ActionPupil {
  void listen(Person speaker); //слушать кого-то

  void watch(BookCharacter character); //смотреть на кого то или что то

  void watch(String kindLook, BookCharacter character); //смотреть именно на человека

  void speak(String phrase, Person listener); //говорить с кем то

  void speak(String phrase); //говорить просто фразу, без определенного слушателя

  void observe(BookCharacter character, String descript); //наблюдать за кем-то (что, его описание)
}