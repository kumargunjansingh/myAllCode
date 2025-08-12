package Exception_Handling;

public class EHP6 { 
	public static void main(String[] args) 
	{
		try {
			int a[] = {};
			System.out.println(a[2]); 
			System.out.println("try-Block"); 
			System.out.println(100/0);
		}
		catch(ArithmeticException e) 
		{
			System.out.println("Arithmetic Exception");
		} 
		catch(ArrayIndexOutOfBoundsException e)  
		{
			System.out.println("ArrayIndex Exception");
		}
	}

}
