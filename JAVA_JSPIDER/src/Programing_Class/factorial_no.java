package Programing_Class;
import java.util.*;  

public class factorial_no {
	
	static void factorial(long a)
	{
		long fact = 1;
		for(long i=1;i<=a;i++)
		{
			fact = fact*i;  
		}
		System.out.println(fact);
	}
	
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a no.");
		long a = sc.nextInt();        
		factorial(a);                  
		               
	}
    
}
