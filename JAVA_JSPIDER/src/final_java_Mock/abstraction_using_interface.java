package final_java_Mock;

interface vehical12
{
      void start();
      void stop();
     
}

class car4 implements vehical12
{

	
	public void start() {
		System.out.println("car starting..");
		
	}

	
	public void stop() {
	System.out.println("stoping car..");
		
	}
	
}

public class abstraction_using_interface {

	public static void main(String[] args) {
		
		car4 c1 = new car4();
		c1.start();
		c1.stop();
		
	}
	
	
}
