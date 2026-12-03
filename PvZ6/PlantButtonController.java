// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

class PlantButtonController {
     private static PlantButtonController PBCinstance;
     private Plant plantToPlant;
     private PlantButton buttonPlanting;
     private PlantButton buttonOne;
     private PlantButton buttonTwo;

   public static PlantButtonController getInstance(){
     if(PBCinstance == null){
       PBCinstance = new PlantButtonController();
     }
     return PBCinstance;
   }

   private PlantButtonController() {

   }

  public void registerButtonOne(PlantButton pButton) {
    buttonOne = pButton;
    pButton.setPlantButtonController(PBCinstance);
  }

  public void registerButtonTwo(PlantButton pButton) {
    buttonTwo = pButton;
    pButton.setPlantButtonController(PBCinstance);
  }

  public void readyToPlant(Plant plant, PlantButton pButton) {
    if (plantToPlant != null) {
      if (buttonPlanting != pButton) {
        buttonPlanting.didNotPlant();
      }
    }
    plantToPlant = plant;
    buttonPlanting = pButton;
  }

  public void notReadyToPlant() {
    plantToPlant = null;
    buttonPlanting = null;
  }

  public Plant getPlantToPlant() {
    Plant plantToPlantTemp = plantToPlant;
    plantToPlant = null;
    if(buttonPlanting != null){
      if (plantToPlantTemp.isPeashooter()) {
        buttonPlanting.planted(2);
      }
      if (plantToPlantTemp.isSunflower()) {
        buttonPlanting.planted(1);
      }
    }
    buttonPlanting = null;
    return plantToPlantTemp;
  }

  public void reportState() {
    System.out.print("ready to plant: ");
    if (plantToPlant == null) {
      System.out.println("none");
    } else {
      System.out.println(plantToPlant);
    }
  }
}
