package ejercicioobserver;

import ejercicioobserver.display.*;
import ejercicioobserver.observer.Observer;
import ejercicioobserver.subject.WheatherData;

public class main {
    public static void main(String[] args) {
        WheatherData wheatherData = new WheatherData();

        Observer observer1 = new CurrentDisplay();
	Observer observer2 = new HeatIndex();
	Observer observer3 = new Forecast();
	Observer observer4 = new WheatherStatistics();

        wheatherData.registerObserver(observer1);
	wheatherData.registerObserver(observer2);
	wheatherData.registerObserver(observer3);
	wheatherData.registerObserver(observer4);

        wheatherData.notifyObserver();
    }
}
