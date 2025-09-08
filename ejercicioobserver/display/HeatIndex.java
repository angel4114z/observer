package ejercicioobserver.display;
import ejercicioobserver.observer.Observer;

	public class HeatIndex implements Display, Observer{
	        private float temp;
	        private float humidity;
		private float pressure;
         
	@Override
        public void display(){
 	       system.out.println("el indice de calor es: ");
               system.out.print(this.pressure);
        }

        @Override
        public void update(float temp, float humidity, float pressure){
        this.temp = temp;
        this.humidity = humidity;
        this.pressure = -8.78469475556 + 1.61139511 * temp + 2.33854883889 * humidity + -0.14611605 * temp * humidity + -0.012308094*temp*temp + -0.0164248277778*humidity*humidity + 2.211732 * 0.001 * temp * temp * humidity + 7.2546 * 0.0001 * temp * humidity * humidity + -3.582 * 0.000001 temp* temp * humidity* humidity;
        display();
        }  
} 
