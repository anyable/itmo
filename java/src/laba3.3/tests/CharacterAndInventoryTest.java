package tests;

import static org.junit.jupiter.api.Assertions.*;

import characters.Baby;
import characters.FrakenBok;
import characters.Item;
import characters.NotHaveItemException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class CharacterAndInventoryTest {
  @Test
  void babyWantsToPlayAboveCuriosityThreshold() {
    Baby friend = new Baby("Friend", 0, 60);

    assertFalse(new Baby("Low", 43, 60).wantToPlay(friend));
    assertTrue(new Baby("High", 44, 60).wantToPlay(friend));
  }

  @Test
  void listeningIncreasesCuriosityByTwentyThree() {
    Baby baby = new Baby("Baby", 10, 60);

    baby.listen(new Baby("Speaker", 0, 60));

    assertEquals(33, baby.getCuriosity());
  }

  @Test
  void inventoryCanAddAndDeleteAnItem() throws Exception {
    Baby baby = new Baby("Baby", 10, 60);
    Item toy = new Item("Toy", "Room", "Wooden toy");

    baby.addItem(toy);
    assertEquals(List.of(toy), baby.getItems());

    baby.deleteItem(toy);
    assertThrows(NotHaveItemException.class, baby::getItems);
  }

  @Test
  void inventoryCanDeleteSeveralItems() throws Exception {
    Baby baby = new Baby("Baby", 10, 60);
    Item toy = new Item("Toy", "Room", "Wooden toy");
    Item book = new Item("Book", "Shelf", "Story book");
    baby.addItem(toy);
    baby.addItem(book);

    baby.deleteItem(new ArrayList<>(List.of(toy, book)));

    assertThrows(NotHaveItemException.class, baby::getItems);
  }

  @Test
  void frakenBokUpdatesItsState() {
    FrakenBok character = new FrakenBok("Bok", "calm", 30, 20, false);

    assertTrue(character.wantToWatch());
    character.setAttentionToWindow(10);
    character.setHurtful(10);
    character.setWatching();

    assertFalse(character.wantToWatch());
    assertEquals(10, character.getHurtful());
    assertTrue(character.getWatching());

    character.stopWatching();
    assertFalse(character.getWatching());
  }

  @Test
  void itemRejectsBlankOrNullFields() {
    assertAll(
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Item(" ", "Room", "Description")),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Item("Toy", "", "Description")),
      () -> assertThrows(IllegalArgumentException.class,
        () -> new Item("Toy", "Room", null))
    );
  }

  @Test
  void babyValidatesAndChangesCharacteristics() {
    Baby baby = new Baby("Baby", 20, 50);
    baby.setCuriosity(35);
    baby.changeVoicePower(-10);
    assertEquals(35, baby.getCuriosity());
    assertEquals(40, baby.getVoicePower());
    assertEquals(385, baby.getVisibility());
    assertThrows(IllegalArgumentException.class, () -> baby.changeVoicePower(-100));
  }

  @Test
  void emptyInventoryRaisesCheckedExceptionWhenFirstItemIsRequested() {
    Baby baby = new Baby("Baby", 20, 50);
    assertThrows(NotHaveItemException.class, baby::getItems);
  }

  @Test
  void bulkInventoryAdditionAndDeletionWork() throws Exception {
    Baby baby = new Baby("Baby", 20, 50);
    Item toy = new Item("Toy", "Room", "Small toy");
    Item book = new Item("Book", "Shelf", "Picture book");

    ArrayList<Item> items = new ArrayList<>(List.of(toy, book));

    baby.addItem(items);
    assertEquals(items, baby.getItems());

    baby.deleteItem(items);
    assertThrows(NotHaveItemException.class, baby::getItems);

    assertThrows(
      IllegalArgumentException.class,
      () -> baby.addItem((ArrayList<Item>) null)
    );
  }

  @Test
  void frakenBokListeningAndWatchingChangeState() {
    Baby baby = new Baby("Baby", 50, 80);
    FrakenBok bok = new FrakenBok("Bok", "focused", 30, 10, false);
    bok.listen(baby);
    assertTrue(bok.getWatching());
    bok.stopWatching();
    assertFalse(bok.getWatching());
    bok.setAttentionToWindow(80);
    assertTrue(bok.wantToWatch());
    assertEquals(80, bok.getVisibility());
    assertThrows(IllegalArgumentException.class, () -> bok.setHurtful(-1));
  }
}
