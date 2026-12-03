// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.awt.image.BufferedImage;

abstract class PlantButton {
  final static int BUTTON_HEIGHT = 40;
  final static int BUTTON_WIDTH = 40;

  protected int xPos;
  protected int yPos;
  protected int sunHave;
  protected int sunRequired;
  protected int timeHave;     // TODO: constructors change
  protected int timeRequired; // TODO: constructors change
  protected int buttonWidth;
  protected int buttonHeight;
  protected boolean selected;
  protected BufferedImage image;
  protected PlantButtonController pbController;

  public PlantButton(int xPos, int yPos, int sunRequired, int timeHave) {
    this(xPos, yPos, sunRequired, 100, timeHave);
  }

  public PlantButton(int xPos, int yPos, int sunRequired, int timeRequired, int timeHave) {
    this(xPos, yPos, sunRequired, timeRequired, timeHave, BUTTON_WIDTH, BUTTON_HEIGHT);
  }

  public PlantButton(int xPos, int yPos, int sunRequired, int timeRequired, int timeHave, int bWidth, int bHeight) {
    this.xPos = xPos;
    this.yPos = yPos;
    this.timeRequired = timeRequired;
    this.timeHave = timeHave;
    this.sunRequired = sunRequired;
    this.sunHave = sunCollect.getInstanceOfSunCollected().getSunCollected();
    buttonWidth = bWidth;
    buttonHeight = bHeight;
    selected = false;
  }

  public void update() {
    if (timeHave < timeRequired) {
      timeHave++;
    }
    sunHave = sunCollect.getInstanceOfSunCollected().getSunCollected();
  }

  public void setPlantButtonController(PlantButtonController pbc){
    pbController = pbc;
  }

  protected boolean checkClickBounds() {
    return (PvZ6.mouseX >= xPos && PvZ6.mouseX <= xPos + buttonWidth)
      && (PvZ6.mouseY >= yPos && PvZ6.mouseY <= yPos + buttonWidth);
  }

  protected boolean timerReady() {
    return timeHave == timeRequired;
  }

  protected boolean affordSun() {
    return sunHave == sunRequired;
  }

  abstract protected void checkMouseClick();

  public void didNotPlant() {
    selected = false;
  }

  public void planted(int cost) {
    timeHave = 0;
    sunCollect.getInstanceOfSunCollected().subtractSun(cost);
    sunHave = sunCollect.getInstanceOfSunCollected().getSunCollected();
    selected = false;
  }

  public void draw() {
    PvZ6.fill(200, 200, 0);
    PvZ6.rect(xPos, yPos, buttonWidth, buttonHeight);
    // TODO drawimage
    if(image != null){
      PvZ6.image(image, xPos, yPos, xPos+buttonWidth, yPos+buttonHeight);
    }
    // shade according to amount of sun needed
    PvZ6.fill(100, 100, 100, 200);  // semi-transparent gray
    PvZ6.rect(xPos, yPos, buttonWidth, buttonHeight * (timeRequired-timeHave)/timeRequired);
    if (selected) { // highlight around button
      PvZ6.noFill();
      PvZ6.strokeWeight(5);
      PvZ6.stroke(255, 255, 0);
      PvZ6.rect(xPos, yPos, buttonWidth, buttonHeight);
      PvZ6.fill(0);
      PvZ6.strokeWeight(1);
      PvZ6.stroke(0);
    }
  }
}
