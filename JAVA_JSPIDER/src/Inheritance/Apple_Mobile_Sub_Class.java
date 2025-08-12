package Inheritance;  
public class Apple_Mobile_Sub_Class extends Mobile_Super_Class {
	Apple_Mobile_Sub_Class(String m, String c, int p){
		this.model = m;
		this.color=c;
		this.price=p;  
	}   
	
	public static void main(String[] args)  
	{
		Apple_Mobile_Sub_Class A1 = new Apple_Mobile_Sub_Class("Iphone15","White",80000);      
		A1.details();              
	}
	
	
	
}    