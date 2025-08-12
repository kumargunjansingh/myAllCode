package Exception_Handling;   

class teenAge extends RuntimeException
{
	teenAge()
	{
		System.out.println("Launda Abhi teen Age me hai");
	}
	teenAge(String msg)
	{
		super(msg);    
	}
	
}                                      

public class CustomException {               

	public static void main(String[] args)
	{
		
		int age = 21;  
		
		try
		{
		if(age<20)
		{
			throw new teenAge();                                      
		}
		else
		{
			System.out.println("Launda Ab Jawan Ho Gyaa.........");
		}
		}
		catch(teenAge e)
		{
			e.printStackTrace();
		}
		System.out.println("Mai Launda Ka Baap..");
		
		
	}
}
