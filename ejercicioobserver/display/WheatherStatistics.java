package ejercicioobserver.display;

import ejercicioobserver.observer.Observer;

public class WheatherStatistics implements Display, Observer{

	private float temp;
	private float humidity;
	private float pressure;

	@Override
	public void display(){
		system.out.println("la tendecia de temperatura es a la alta ");
		system.out.print(temp + " " + this.humidity + " " +this.pressure);

	}

	@Override
	public void update(float temp, float humidity, float pressure){
	this.temp = temp;
	this.humidity = humidity;
	this.pressure = pressure;

	display();
	}

}
