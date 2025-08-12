package Abstraction;


abstract class shape
{
	abstract void area();    
}
class triangle extends shape
{
	void area()
	{  
		System.out.println("Area of Triangle");           
		System.out.println("B*h/2");
	}  
}  

class circle extends shape
{
	void area()
	{
		System.out.println("Area of circle");    
		System.out.println("3.14*r*r");                  
	}
}            
public class Abstraction1 { 
	public static void main(String[] args)  
	{		                             
		circle c1 = new circle();  
		c1.area();   
	
		
		
		triangle t1 = new triangle(); 
		t1.area();                    
	}
}  