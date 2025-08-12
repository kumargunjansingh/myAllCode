package Method_Overriding;  

class Car{
	void startEngine()
	{
		System.out.println("Engine-Started");
	}
	void stopEngine()
	{      
		System.out.println("Stop-Engine");
	}
	 void topSpeed() {
		System.out.println("100-200km/h");
	}
}

class Lamborghini extends Car{
	 void topSpeed(){
		System.out.println("300-320km/h");
  }
}

public class MethodOverriding { 
  public static void main(String[] args)
  {
	Lamborghini l1 = new Lamborghini();
	l1.startEngine();   
	l1.stopEngine();
	l1.topSpeed();    
	
	Car c1 = new Car();
	c1.topSpeed();
	
  }
}
