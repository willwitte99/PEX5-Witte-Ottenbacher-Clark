// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.awt.image.BufferedImage;

/**
 * represents the sun that a sunflower produces
 * (this is not the sun collection value)
 */
class Sun {
  private int xPos;
  private int yPos;
  private int size;
  private BufferedImage image;

  public Sun(int xPos, int yPos) {
    this(xPos, yPos, 40);
  }

  public Sun(int xPos, int yPos, int size) {
    this.xPos = xPos;
    this.yPos = yPos;
    this.size = size;
    image = PvZ6.loadImage("Sun_PvZ2.png");
  }

  public void draw() {
    PvZ6.image(image, xPos, yPos, xPos+size, yPos-size);
  }
}
