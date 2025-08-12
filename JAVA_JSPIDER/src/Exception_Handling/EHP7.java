package Exception_Handling;

public class EHP7 { 
	public static void main(String[] args)  
	{
		try
		{
			System.out.println(100/0);  
			int []a = {};
			System.out.println(a[2]); 
			System.out.println("Try-Block");
		} 
		catch(Throwable e)  
		{
			System.out.println("There is an exception");
		}
	}

}
