// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

/** the things peashooters make and shoot
  */
class Pea {
  public int xPos;
  public int yPos;
  private int size;
  private int speed;

  public Pea(int xPos, int yPos) {
    this(xPos, yPos, 15);
  }

  public Pea(int xPos, int yPos, int size) {
    this.xPos = xPos;
    this.yPos = yPos;
    this.size = size;
    speed = PvZ6.PEA_SPEED;
  }

  public void draw() {
    update();
    PvZ6.fill(0,175,0);
    PvZ6.stroke(0,100,0);
    PvZ6.circle(xPos, yPos-PvZ6.PEA_PEASHOOTER_Y_OFFSET, size);
  }

  public void update(){
    xPos += speed;
  }

  public int getSize(){
    return size;
  }
}
