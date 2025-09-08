package ejercicioobserver.display;

import ejercicioobserver.observer.Observer;

public class CurrentDisplay implements Display, Observer{

    private float temp;
    private float humidity;
    private float pressure;

    @Override
    public void display() {
       
        System.out.println("estado actual del tiempo: ");// + this.temp + "°C, " + this.humidity + "% humedad relativa", this.pressure + "mbar presion");
        System.out.println(this.temp);
        System.out.println(this.humidity);
        System.out.println(this.pressure);
    }

    @Override
    public void update(float temp, float humidity, float pressure) {
        this.temp = temp;
        this.humidity = humidity;
        this.pressure = pressure;
        
        display();
    }
    
}
