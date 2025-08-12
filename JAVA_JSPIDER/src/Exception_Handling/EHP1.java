package Exception_Handling;

public class EHP1 { 
	
	public static void main(String[] main)
	{ 
		
		System.out.println("Statement-1");   
		try {
		System.out.println(100/0);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Divide by zero");
		}
		System.out.println("Statement-2");  
		System.out.println("Statement-3");  
		System.out.println("Statement-4");     
		
	}
	

}
