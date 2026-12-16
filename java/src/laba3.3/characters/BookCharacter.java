package characters;

import java.util.ArrayList;

public abstract class BookCharacter {
  private final String name;
  private final Role role;
  private final String city;
  //нет гарантии что одинаковые предметы не хранятся в массиве
  private ArrayList<Item> items = new ArrayList<>(); //посмотреть как выделяется
  public abstract String describe();

  protected BookCharacter(String name, Role role, String city) {
    checkEmptyNull(name, "name");
    checkEmptyNull(city, "city");

    this.name = name;
    this.role = role;
    this.city = city;
  }

  protected static void checkEmptyNull(String value, String nameParametrs) {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("Not correct " + nameParametrs + " does not be null/empty");
    }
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
    if (items == null || items.isEmpty()) {
      throw new NotHaveItemException(name);
    }

    return new ArrayList<>(items);
  }

  public void addItem(Item item) {
    if (item == null) {
      throw new IllegalArgumentException("Not correct Item");
    }
    items.add(item);
  }

  public void addItem(ArrayList< Item > newItems) {
    if (newItems == null) {
      throw new IllegalArgumentException("List can not be null");
    }
    ArrayList< Item > copy = new ArrayList<>(items);
      try {
        for (int i = 0; i < newItems.size(); ++i) {
          addItem(newItems.get(i));
        }
      } catch (IllegalArgumentException e) {
        items = null;
        items = copy;
        throw e;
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
    for (Item m : item) {
      this.deleteItem(m);
    }
  }

}
