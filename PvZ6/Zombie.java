// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.awt.image.BufferedImage;

/** everyone knows what a zombie is
  *
  */
class Zombie {
  public int health;
  public int xPos;
  public int yPos;
  private int size;
  private BufferedImage image;
  private int speed;
  // moveCounter counts down, when
  // the value reaches zero, the
  // zombie moves forward one and the
  // counter resets
  private int moveCounter;

  public Zombie(int xPos, int yPos) {
    this(xPos, yPos, 60, 30);
  }

  public Zombie(int xPos, int yPos, int size, int health) {
    this.xPos = xPos;
    this.yPos = yPos;
    this.size = size;
    this.health = health;
    speed = PvZ6.ZOMBIE_SPEED;
    moveCounter = speed;
    image = PvZ6.loadImage("ZombieHD.png");
  }

  public void draw() {
    update();
    PvZ6.image(image, xPos, yPos, xPos+size, yPos-size*400/250);
  }

  public void update(){
    moveCounter--;
    if(moveCounter == 0){
      xPos -= 1;
      moveCounter = speed;
    }
  }

  public void die(){
    PvZ6.game.zombie = null;
  }

  public void setHealth(int newHealth){
    this.health = newHealth;
  }
}
