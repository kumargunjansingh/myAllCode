package Exception_Handling;

public class EHP5 { 
	public static void main(String[] args) 
	{
		try {
			System.out.println("Try-Block");
		try {
			System.out.println("nested-try");  
			System.out.println(100/0);
		} 
		catch(ArithmeticException e)
		{
			System.out.println("arithmetic exception");
		}
		int[] a = {}; 
		
		System.out.println(a[2]);
		
	}

		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("ArrayIndex Exception");
		}
		
}
}
