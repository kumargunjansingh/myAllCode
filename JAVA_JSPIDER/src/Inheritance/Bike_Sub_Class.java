package Inheritance;

public class Bike_Sub_Class extends Vehical_Super_Class {

	public static void main(String[] args) {
		
		Bike_Sub_Class b1 = new Bike_Sub_Class();
		b1.name="z900";
		b1.color="Green";
		b1.price=135000;
		System.out.println(b1.name);
		System.out.println(b1.color);
		System.out.println(b1.price);  
		b1.engine();
		b1.stopEngine();  
		
		
		
	}

}
