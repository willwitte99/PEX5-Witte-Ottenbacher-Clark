// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

/** a plant that shoots peas
  */
class Peashooter extends Plant {

  // the value of the peaShootCountdown is decremented
  // each time ShootPea is called
  // when the time reaches zero, a new Pea
  // object is instantiated and the
  // countdown value is reset
  private int peaShootCountdown;

  public Peashooter() {
    this(PvZ6.LAWN_SIZE);
  }

  public Peashooter(int size) {
    health = PvZ6.PEASHOOTER_HEALTH;
    this.size = size;
    image = PvZ6.loadImage("plant-peashooter.png");
    peaShootCountdown = PvZ6.PEASHOOTER_COUNTDOWN;
  }

  public void draw(){
    update();
    super.draw();
  }

   public void update(){
     shootPea(); // TODO: should not always shoot peas
   }

  public void shootPea(){
    peaShootCountdown--;
    if(peaShootCountdown == 0){
      PvZ6.game.pea.add(new Pea(xPos+9*PvZ6.LAWN_SIZE/10, yPos));
      peaShootCountdown = PvZ6.PEASHOOTER_COUNTDOWN;
    }
  }

  /* this method isn't actually needed
   * you can use instanceof operator instead
   */
  public boolean isSunflower(){
    return false;
  }

  /* this method isn't actually needed
   * you can use instanceof operator instead
   */
  public boolean isPeashooter(){
    return true;
  }

  // do nothing
  // there is no collecting sun from a Peashooter
  public void collectSun(){}

}
