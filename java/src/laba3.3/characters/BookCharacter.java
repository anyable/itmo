package characters;

import java.util.ArrayList;

public abstract class BookCharacter {
  private final String name;
  private final Role role;
  private final String city;
  //нет гарантии что одинаковые предметы не хранятся в массиве
  private ArrayList<Item> items = new ArrayList<>(); //посмотреть как выделяется
  public abstract String describe();

  //защитила
  protected BookCharacter(String name, Role role, String city) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name character does not be empty or null");
    }
    //если не роль будет то автоматическое исключение
    if (city == null || city.isBlank()) {
      throw new IllegalArgumentException("City live does not be empty or null");
    }
    this.name = name;
    this.role = role;
    this.city = city;
  }

  public final String getName() {
    return name;
  }

  public final Role getRole() {
    return role;
  }

  public final String getCity() {
    return city;
  }

  public ArrayList< Item > getItems() throws NotHaveItemException {
    if (items == null) {
      throw new NotHaveItemException(name);
    }

    return items;
  }

  public void addItem(Item item) {
    items.add(item);
  }

  //протестить кажется как-будто не работает
  public void addItem(ArrayList< Item > newItems) {
    for (int i = 0; i < items.size(); ++i) {
      addItem(newItems.get(i));
    }
  }

  public void deleteItem(Item item) {
    if (item == null) {
      throw new IllegalArgumentException("item does not be null");
    }
    for (int i = 0; i < items.size(); ++i) {
      if (items.get(i).equals(item)) {
        items.remove(i);
        break;
      }
    }
  }

  public void deleteItem(ArrayList< Item > item) {
    if (item == null) {
      throw new IllegalArgumentException("List item does not be null");
    }
    for (int i = 0; i < item.size(); ++i) {
      this.deleteItem(item.get(i));
    }
  }

  //проверка на корректность строки
  protected static void checkEmptyNull(String value, String nameParametrs) {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("Not correct " + nameParametrs + " does not be null/empty");
    }
  }
}
