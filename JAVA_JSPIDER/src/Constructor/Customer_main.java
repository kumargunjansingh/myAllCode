package Constructor;
import java.util.*;   

class customer{
	
	String custname;
	String custemail;
	long custphone;      
	
	customer(String arg1,String arg2,long arg3)  
	{
		custname=arg1;
		custemail=arg2;
		custphone=arg3;  
	}
	
	void display()
	{
		System.out.println("name: "+custname+"Email: "+custemail +"phone: "+custphone);      
	}
	
}


public class Customer_main { 
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Customer Name");  
		String name = sc.nextLine();    
		System.out.println("Enter email id");
		String email = sc.nextLine();
		System.out.println("Enter Phone Number");  
		long phone = sc.nextLong();  
		
		customer cust = new customer(name,email,phone);  
		cust.display();  
		
		
	}

}


  