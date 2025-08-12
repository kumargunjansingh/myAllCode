package Exception_Handling; 
import java.util.*;

public class EHP10_Finally {  
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);   
		try {
			System.out.println("Try-Block");
		}  
		catch(ArithmeticException e)  
		{
			System.out.println("catch-Block");
		}
		finally {
			sc.close();  
			System.out.println("Finally-Block");
		}
	}
	

}
