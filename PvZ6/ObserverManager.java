import java.util.ArrayList;

class ObserverManager {
    private ArrayList<Observer> observer;

    public ObserverManager(){
        observer = new ArrayList<Observer>();
    }

    public void attach(Observer observer){
        this.observer.add(observer);
    }

    public void notifyObservers(){
        for(Observer o : observer){
            o.update();
        }
    }
}