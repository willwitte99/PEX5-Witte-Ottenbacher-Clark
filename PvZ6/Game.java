// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.util.ArrayList;

class Game{
  private static Game theGame;
  public Zombie zombie;  // there is only one zombie in this game
  public Zombie zombie2;
  private LawnSquare lawn[];
  private LawnSquare lawn2[];
  public ArrayList<Pea> pea;
  private ObserverManager oManager = new ObserverManager();

  private PlantButton sunFlowerButton;
  private PlantButton peaShooterButton;
  private PlantButtonController plantButtonController;
  private boolean gameOver = false;

  public Game theGame(){
    return theGame;
  }

  public Game(){
    initialize();
    theGame = this;
  }

  public static Game getInstance(){
        if (theGame == null){
            theGame = new Game();
        }
        return theGame;
   }

  public ObserverManager getOManager(){
    return this.oManager;
  }
  
  private void initialize(){
     sunFlowerButton = new SunflowerButton(30, 10, 1);   //Changed the constructors to use sun
     peaShooterButton = new PeashooterButton(30, 60, 2);
     plantButtonController = PlantButtonController.getInstance();
     plantButtonController.registerButtonOne(sunFlowerButton);
     plantButtonController.registerButtonOne(peaShooterButton);

     lawn = new LawnSquare[PvZ6.NUM_COLS];
     for (int i = 0; i < PvZ6.NUM_COLS; i++) {
        lawn[i] = new LawnSquare(PvZ6.LAWN_SIZE * i + PvZ6.LAWN_LEFT_EDGE, 120);
     }

     lawn2 = new LawnSquare[PvZ6.NUM_COLS];
     for (int i = 0; i < PvZ6.NUM_COLS; i++) {
        lawn2[i] = new LawnSquare(PvZ6.LAWN_SIZE * i + PvZ6.LAWN_LEFT_EDGE, 60);
     }



     pea = new ArrayList<Pea>();

     zombie = new Zombie(PvZ6.NUM_COLS*PvZ6.LAWN_SIZE + PvZ6.LAWN_LEFT_EDGE, 180);
     zombie2 = new Zombie(PvZ6.NUM_COLS*PvZ6.LAWN_SIZE + PvZ6.LAWN_LEFT_EDGE-5, 120);
     //Notify observer peashooter when zombie is created
     this.getOManager().notifyObservers();
  }

  // game over state

  public boolean isGameOver(){
    return gameOver;
  }

  /** ends the game if this zombie has reached the left edge of the lawn.
    * takes a Zombie as a parameter so it still works if the game ends
    * up with more than one zombie (waves) - just call it for each zombie.
    */
  private void checkForGameOver(Zombie z){
    if (z != null && z.xPos <= PvZ6.LAWN_LEFT_EDGE) {
      gameOver = true;
    }
  }

  /** the end screen. drawn instead of the lawn once the game is over */
  private void drawGameOver(){
    PvZ6.background(0, 0, 0);
    PvZ6.fill(200, 0, 0);
    PvZ6.textFont(PvZ6.createFont("Georgia", 56));
    PvZ6.text("GAME OVER", 120, PvZ6.height/2 - 30);
    PvZ6.fill(255);
    PvZ6.textFont(PvZ6.font);
    PvZ6.text("The zombie reached your house!", 100, PvZ6.height/2 + 30);
  }

  public void draw(){
        // once the game is over, only the end screen is drawn
     if (gameOver) {
        drawGameOver();
        return;
     }

     PvZ6.background(0, 150, 0);   // middle green
     PvZ6.fill(50);                //dark gray
     PvZ6.rect(0, 0, PvZ6.LAWN_LEFT_EDGE, PvZ6.height); // place for plant buttons
     PvZ6.fill(255);
     PvZ6.text("sun: "+ sunCollect.getInstanceOfSunCollected().getSunCollected(), 10, PvZ6.height-30);

     sunFlowerButton.update();
     sunFlowerButton.draw();
     peaShooterButton.update();
     peaShooterButton.draw();

     for (LawnSquare ls : lawn) {
        ls.draw();
     }

     for (LawnSquare ls : lawn2) {
        ls.draw();
     }

     for (Pea p : pea) {
        p.draw();
     }

     if (zombie != null){
       zombie.draw();
     }
     if (zombie2 != null){
       zombie2.draw();
     }
   
     // check to see if zombie made it to left edge of lawn
     checkForGameOver(zombie);
     checkForGameOver(zombie2);
     if (gameOver) {
        drawGameOver();
        PvZ6.noLoop();   // stop the game loop - nothing moves after this
        return;
     }

     // Goes through each pea present, if it hits zombie, then decrement health by 10
     // When health reaches zero, call die() on zombie which sets it to null
     // Notify pea that zombie is now null in the game
     for (Pea p : pea){
      if (zombie != null && p != null){
         if (overlaps(p, zombie)){
            zombie.setHealth(zombie.health - 10);
            if (zombie.health == 0){
               zombie = null;
               this.getOManager().notifyObservers();
            }
         }
      }
      if (zombie2 != null && p != null){
         if (overlaps(p, zombie2)){
            zombie2.setHealth(zombie2.health - 10);
            if (zombie2.health == 0){
               zombie2 = null;
               this.getOManager().notifyObservers();
            }
         }
      }
   }
  }
  public void update(){
  }

  public void mouseClicked() {
   // gameover check
   if (gameOver) {
    return;
   }

  sunFlowerButton.checkMouseClick();
  peaShooterButton.checkMouseClick();
  for (LawnSquare ls : lawn) {
    ls.mouseClick();
  }
  for (LawnSquare ls : lawn2) {
    ls.mouseClick();
  }
}

private boolean overlaps(Pea pea, Zombie zombie) {
    return pea.xPos < zombie.xPos + 1
        && pea.xPos + 1 > zombie.xPos
        && pea.yPos < zombie.yPos + 1
        && pea.yPos + 1 > zombie.yPos;
}

}
