package ejercicioobserver.subject;

import ejercicioobserver.observer.*;
import java.util.ArrayList;
import java.util.List;

public class WheatherData implements Subject{

    private List<Observer> observers = new ArrayList();

    public float getTemperature(){
        return (float) 4.2;
    }
    public float getHumidity(){
        return (float) 82.4;
    }
    public float getPressure(){
        return (float) 1024.2;
    }

    
    public void measurementChanged(){

        float temperature = getTemperature();
        float humidity = getHumidity();
        float pressure = getPressure();

    }
    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }
    @Override
    public void removeOberserver(Observer observer) {
        observers.remove(observer);
    }
    @Override
    public void notifyObserver() {
         for (Observer observer : observers){
            observer.update(getTemperature(), getHumidity(), getPressure());
         }
    }
  

    
}
