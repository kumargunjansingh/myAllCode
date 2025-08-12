package multithreading;

public class Sleep_Method {
	public static void main(String[] args)
	{
		
		System.out.println("Program Strats..");  
		try
		{
			Thread.sleep(5000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();  
		}
		System.out.println("Program Ends");
		
		
	}

}  