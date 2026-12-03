// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.util.ArrayList;

class Game{
  private static Game theGame;
  public Zombie zombie;  // there is only one zombie in this game
  private LawnSquare lawn[];
  public ArrayList<Pea> pea;
  private ObserverManager oManager = new ObserverManager();

  private PlantButton sunFlowerButton;
  private PlantButton peaShooterButton;
  private PlantButtonController plantButtonController;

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

     pea = new ArrayList<Pea>();

     zombie = new Zombie(PvZ6.NUM_COLS*PvZ6.LAWN_SIZE + PvZ6.LAWN_LEFT_EDGE, 180);
     //Notify observer peashooter when zombie is created
     this.getOManager().notifyObservers();
  }

  public void draw(){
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

     for (Pea p : pea) {
        p.draw();
     }

     if (zombie != null){
       zombie.draw();
     }

     // Goes through each pea present, if it hits zombie, then decrement health by 10
     // When health reaches zero, call die() on zombie which sets it to null
     // Notify pea that zombie is now null in the game
     for (Pea p : pea){
      if (zombie != null){
         if (p.xPos == zombie.xPos && p.yPos == zombie.yPos){
            zombie.setHealth(zombie.health - 10);
            if (zombie.health == 0){
               zombie.die();
               this.getOManager().notifyObservers();
            }
         }
      }
     }
  }
  public void update(){
  }

  public void mouseClicked() {
  sunFlowerButton.checkMouseClick();
  peaShooterButton.checkMouseClick();
  for (LawnSquare ls : lawn) {
    ls.mouseClick();
  }
}

}
