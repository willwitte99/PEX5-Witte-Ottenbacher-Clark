// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

class PeashooterButton extends PlantButton {

  public PeashooterButton(int xPos, int yPos, int sunRequired) {
    super(xPos, yPos, sunRequired, 0);
    image = PvZ6.loadImage("plant-peashooter.png");
  }

  public PeashooterButton(int xPos, int yPos, int sunRequired, int timeRequired, int timeHave) {
    super(xPos, yPos, sunRequired, timeRequired, timeHave, BUTTON_WIDTH, BUTTON_HEIGHT);
    image = PvZ6.loadImage("plant-peashooter.png");
  }

  public PeashooterButton(int xPos, int yPos, int sunRequired, int timeRequired, int timeHave, int bWidth, int bHeight) {
    super(xPos, yPos, sunRequired, timeRequired, timeHave, bWidth, bHeight);
    image = PvZ6.loadImage("plant-peashooter.png");
  }

  protected void checkMouseClick() {
    if (checkClickBounds()) {
      if (timerReady() && affordSun()) {
        selected = !selected;
        if (selected) {
          pbController.readyToPlant(new Peashooter(), this);
        } else {
          pbController.notReadyToPlant();
        }
      }
    }
  }
}
