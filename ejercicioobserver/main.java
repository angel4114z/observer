package ejercicioobserver;

import ejercicioobserver.display.CurrentDisplay;
import ejercicioobserver.observer.Observer;
import ejercicioobserver.subject.WheatherData;

public class main {
    public static void main(String[] args) {
        WheatherData wheatherData = new WheatherData();

        Observer observer = new CurrentDisplay();

        wheatherData.registerObserver(observer);

        wheatherData.notifyObserver();
    }
}
