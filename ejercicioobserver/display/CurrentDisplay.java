package ejercicioobserver.display;

import ejercicioobserver.observer.Observer;

public class CurrentDisplay implements Display, Observer{

    private float temp;
    private float humidity;
    private float pressure;

    @Override
    public void display() {
       
        System.out.println("estado actual del tiempo: ");;
        System.out.println(this.temp + "ºC ");
        System.out.println(this.humidity + "% humedad relativa, ");
        System.out.println(this.pressure + "mbar de presion");
    }

    @Override
    public void update(float temp, float humidity, float pressure) {
        this.temp = temp;
        this.humidity = humidity;
        this.pressure = pressure;
        
        display();
    }
    
}
