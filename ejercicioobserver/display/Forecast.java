package ejercicioobserver.display;
import ejercicioobserver.observer.Observer;

public class ForecastDisplays implements Display, Observer{
	private float temp;
        private float humidity;
     	private float pressure;
        
	@Override
        public void display(){
        	system.out.println("el dia que viene la temperatura va a ser: ");
                system.out.print(temp + "C " + this.humidity + "% " +this.pressure + "mbar ");
        }
          
	
	@Override         
	public void update(float temp, float humidity, float pressure){
        	this.temp = temp+1;
        	this.humidity = humidity+1;
        	this.pressure = pressure+1;
          
		display();
         }  
} 
