public class sunCollect {
     // private static obj of same class, other attributes as well.
    private static sunCollect numCollected;
    private int value;

    // Private constructor
    private sunCollect(){
        value = 0;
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

    public int getSunCollected(){
        return this.value;
    }
}
