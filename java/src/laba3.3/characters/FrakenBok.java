package characters;

import java.util.Objects;

public final class FrakenBok extends Person implements Visibility{
  private String view;
  private int attentionToWindow;
  private int hurtful;
  private boolean watching;

  public FrakenBok(String name, String view, int attentionToWindow,
    int hurtful, boolean watching) {
      super(name, Role.PACEFUL, "Westergeland", 45, Gender.WOMAN, "housekeeper");
      if (attentionToWindow < 0) {
        throw new IllegalArgumentException("Not correct attention to window, not be negative");
      }
      if (hurtful < 0) {
        throw new IllegalArgumentException("Not correct hurtful, not be negative");
      }
      checkEmptyNull(view, "view");
      this.view = view;
      this.attentionToWindow = attentionToWindow;
      this.hurtful = hurtful;
      this.watching = watching;
  }

  public String getView() {
    return view;
  }

  public int getAttentionToWindow() {
    return attentionToWindow;
  }

  public int getHurtful() {
    return hurtful;
  }

  public boolean getWatching() {
    return watching;
  }

  public void setView(String newView) {
    checkEmptyNull(newView, "view");
    this.view = newView;
  }

  public void setAttentionToWindow(int value) {
    if (value < 0) {
      throw new IllegalArgumentException("Value must not be negative");
    } else {
      this.attentionToWindow = value;
    }
  }

  public void setHurtful(int value) {
    if (value < 0) {
      throw new IllegalArgumentException("Value must not be negative");
    } else {
      this.hurtful = value;
    }
  }

  public void setWatching() {
    this.watching = !this.watching;
  }

  public void ignore(Person person) {
    System.out.println(getName() + " ignores " + person.getName());
  }

  public void stopWatching() {
    this.watching = false;
  }

  public boolean wantToWatch() {
    return attentionToWindow > 20;
  }

  @Override
  //некорректная логика
  public void listen(Person speaker) {
    if (speaker instanceof Baby && hurtful < 20) {
      Baby baby = (Baby) speaker;

      if (baby.getVoicePower() > 40) {
          this.watching = true;
        System.out.println(getName() + " listen " + speaker.getName());
      } else {
          this.watching = false;
        System.out.println(getName() + " does not hear " + speaker.getName());
      }
    } else if (hurtful < 20) {
      this.watching = true;
      System.out.println(getName() + " listen " + speaker.getName());
    } else {
      this.watching = false;
      System.out.println(getName() + " does not listen " + speaker.getName());
    }
  }

  @Override
  public void watch(BookCharacter character) {
    if (watching) {
      System.out.println(getName() + " watch over " + character.getName());
    } else {
      this.setWatching();
      System.out.println(getName() + " watch over " + character.getName());
    }
  }

  @Override
  public void watch(String kindLook, BookCharacter character) {
    if (watching) {
      System.out.println(getName() + " " + kindLook + " watch over " + character.getName());
    } else {
      this.setWatching();
      System.out.println(getName() + " " + kindLook + " watch over " + character.getName());
    }
  }

  @Override
  public void speak(String phrase, Person listener) {
    if (hurtful < 40) {
      System.out.println(getName() + " speak " + listener.getName() + " " + phrase);
    } else {
      System.out.println(getName() + " does not speak to " + listener.getName());
    }
  }

  @Override
  public void speak(String phrase) {
    System.out.println(getName() + " say " + phrase);
  }

  @Override
  public void observe(BookCharacter character, String descript) {
    if (attentionToWindow > 17) {
      System.out.println(getName() + " observe " + descript + " " + character.getName());
    } else {
      System.out.println(getName() + " does not observe " + character.getName());
    }
  }

  @Override
  public int getVisibility() {
    return view.hashCode() + attentionToWindow * 2;
  }

  @Override
  public String describe() {
    return getName() + "- housekeeper, she love her cat and listen radio";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    FrakenBok fr = (FrakenBok) o;
    return super.equals(fr) && this.view.equals(fr.getView())
    && this.hurtful == fr.getHurtful()
    && this.attentionToWindow == fr.getAttentionToWindow()
    && this.watching == fr.getWatching();
  }

  @Override
  public int hashCode() {
    return Objects.hash(getName(), view, hurtful, attentionToWindow, watching);
  }

  @Override
  public String toString() {
    return "FrakenBok{" + "name=" + getName() + ", role=" + getRole()
      + ", city=" + getCity() + ", age= " + getAge() + ", gender= " + getGender()
      + ", occupation= " + getOccupation() + ", view=" + this.view
      + ", hurtful=" + this.hurtful + ", attentionToWindow=" + this.attentionToWindow
      + ", watching=" + this.watching + "}";
  }
}