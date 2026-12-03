// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

class SunflowerButton extends PlantButton {

  public SunflowerButton(int xPos, int yPos, int sunRequired) {
    super(xPos, yPos, sunRequired, 100);
            image = PvZ6.loadImage("Sunflower2009HD.png");

  }

  public SunflowerButton(int xPos, int yPos, int sunRequired, int timeRequired, int timeHave) {
    super(xPos, yPos, sunRequired, timeRequired, timeHave, BUTTON_WIDTH, BUTTON_HEIGHT);
            image = PvZ6.loadImage("Sunflower2009HD.png");

  }

  public SunflowerButton(int xPos, int yPos, int sunRequired, int timeRequired, int timeHave, int bWidth, int bHeight) {
   super(xPos, yPos, sunRequired, timeRequired, timeHave, bWidth, bHeight);
           image = PvZ6.loadImage("Sunflower2009HD.png");

  }

  protected void checkMouseClick() {
    if (checkClickBounds()) {
      if (timerReady() && affordSun()) {
        selected = !selected;
        if (selected) {
          pbController.readyToPlant(new Sunflower(), this);
          // TODO: subclass to construct correct object
        } else {
          pbController.notReadyToPlant();
        }
      }
    }
  }
}
