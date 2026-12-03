// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

/**
 * this is a plant that produces sunshine
 */
class Sunflower extends Plant {
  Sun sun;
  int sunCounter;

  public Sunflower() {
    this(60);
  }

  public Sunflower(int size) {
    health = PvZ6.SUNFLOWER_HEALTH;
    this.size = size;
    image = PvZ6.loadImage("Sunflower2009HD.png");
    sunCounter = 0;
    sun = null;
  }

  public void draw() {
    update();
    super.draw();
    if (sun != null) {
      sun.draw();
    }
  }

  public void update() {
    if (sun == null) {
      sunCounter++;
    }
    if (sunCounter == PvZ6.SUN_TIME_DELAY) {
      sun = new Sun(xPos, yPos-size/2);
      sunCounter = 0;
    }
  }
  public void collectSun() {
    if (sun != null) {
      sunCollect.getInstanceOfSunCollected().addSun(1);
      sun = null;
    }
  }

  public boolean isSunflower() {
    return true;
  }

  public boolean isPeashooter() {
    return false;
  }
}
