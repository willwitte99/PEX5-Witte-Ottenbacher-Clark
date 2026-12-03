public class sunCollect {
     // private static obj of same class, other attributes as well.
    private static sunCollect numCollected;
    private int value;

    // Private constructor
    private sunCollect(){
        value = 1; //start with 1 to plant a sunflower
    }

    // public static getInstance method
    public static sunCollect getInstanceOfSunCollected(){
        if (numCollected == null){
            numCollected = new sunCollect();
        }
        return numCollected;
    }

    public void addSun(int newValue){
        this.value = this.value + newValue;
    }

    public void subtractSun(int newValue){
        if (this.value > 0) {
            this.value = this.value - newValue;
        }
    }

    public int getSunCollected(){
        return this.value;
    }
}
