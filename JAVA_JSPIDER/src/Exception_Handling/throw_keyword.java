package Exception_Handling;  
import java.util.*;

class youngerException extends RuntimeException 
{
	 youngerException(String msg)
	 {
		 super(msg);   
	 }
}


public class throw_keyword {           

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
