package Inheritance;

public class Truck_Sub_Class extends Vehical_Super_Class {
	
	public static void main(String[] args)
	{
		Truck_Sub_Class t1 = new Truck_Sub_Class();
		t1.name="tata";
		t1.color="Red";
		t1.price=3000000;
		System.out.println(t1.name);
		System.out.println(t1.color);
		System.out.println(t1.price);  
		t1.engine();
		t1.stopEngine();  	
	}
}  