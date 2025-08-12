package Abstraction;  

abstract class Animal{
	String name;
	String color;
	int age;
	
	Animal(String n, String c, int a)  
	{
		this.name = n;
		this.color = c;
		this.age = a;  
	}
	
	abstract void eat();
	abstract void sound();  
	
}


 class Dog extends Animal
 {
	 Dog(String n,String c,int a)
	 {
		 super(n,c,a);   
	 }  
	 
	 void eat()
	 {
		 System.out.println("Chicken");
	 } 
	 
	 void sound()
	 {
		 System.out.println("Bark");
	 }  
	 
 }
 
public class Abstraction3 {  
	public static void main(String[] args)  
	{
		Dog am = new Dog("German Shepherad","Black",2);    
		System.out.println(am.name); 
		System.out.println(am.color);
		System.out.println(am.age);  
		
		am.eat();
		am.sound();  
		
	}
	

}
