package final_java_Mock;   

class youngerException extends RuntimeException
{
	
	youngerException()
	{
		System.out.println("you are not eligble for vote");
	}
	
}

public class custom_unchecked_exception {
	
	public static void main(String[] args) {
		
		int age = 20;
		
		try
		{  
			if(age<=18)
			{
			   throw new youngerException();  
			}
			else
			{
				System.out.println("Vote Done");
			}
		}
		catch(youngerException e)
		{
			e.printStackTrace();    
		}
		
//		System.out.println("Gunjan Singh");  
		
		
	}

}
