package final_java_Mock;

abstract class vehical
{
	abstract void start();
	abstract void stop();
	
}

class car2 extends vehical
{
	void start()
	{
		System.out.println("car is starting...");
	}
	
	void stop()
	{
		System.out.println("car is stop..");
	}
}


public class abstraction_using_abstract_class {
	
	public static void main(String[] args) {
		
		car2 c1 = new car2();
		c1.start();
		c1.stop();  
		
		
		
	}

}
