package JAVA_MOCK;

import java.util.Scanner;

class youngerException extends RuntimeException 
{
	 youngerException(String msg)
	 {
		 super(msg);   
	 }  
}

public class customUncheckedException {
	public static void main(String[] args)  
	{
		Scanner sc = new Scanner(System.in);  
		System.out.println("Enter age:");  
		int age = sc.nextInt();  
		
		try {
		if(age<18)
		{
			throw new youngerException("You are not eligible to vote");  
		}
		else {
			System.out.println("Vote Successfully");
		}
		}
		catch(youngerException e)  
		{
			e.printStackTrace();
		}
		System.out.println("Gunjan Singh");
		
	}
	
}
