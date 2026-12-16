package audio;

import utilits.Utilits;

public record Sound(Volume volume, Mood mood, int duration, boolean playing) {
  public Sound {
    Utilits.checkNull(volume, "Volume");
    Utilits.checkNull(mood, "Mood");
    if (duration < 0) {
      throw new IllegalArgumentException("Duration does be negative");
    }
  }

  public Volume getVolume() {
    return volume;
  }

  public Mood getMood() {
    return mood;
  }

  public int getDuration() {
    return duration;
  }

  public boolean getIsPlaying() {
    return playing;
  }
}
