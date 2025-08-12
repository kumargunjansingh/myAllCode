package Inheritance;

public class Car_Sub_Class extends Vehical_Super_Class {

	
public static void main(String[] args) {
		
	Car_Sub_Class c1 = new Car_Sub_Class();

	c1.name="Nexon";
	c1.color="White";
	c1.price=1465000;
	System.out.println(c1.name);
	System.out.println(c1.color);
	System.out.println(c1.price);
	c1.engine();
	c1.stopEngine();  
	
}
}
