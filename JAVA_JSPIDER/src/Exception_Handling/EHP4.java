package Exception_Handling;

public class EHP4 {

	public static void main(String[] args) {
		
		try
		{
			System.out.println("Try-Block"); 
			System.out.println(100/0); 
			int a[] = {}; 
			System.out.println(a[2]);  
			
		}
		
		catch(ArithmeticException e)
		{
			System.out.println("Arithmetic Exception");
		}
	}

}
