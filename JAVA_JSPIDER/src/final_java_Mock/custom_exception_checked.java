package final_java_Mock;  

class youngerageException extends Exception  
{
	
	youngerageException()
	{
		System.out.println("you are not eligble for vote");
	}
	
}

public class custom_exception_checked {
	
	static void checkEligbility(int age) throws youngerageException
	{
		
		if(age<18)
		{
			throw new youngerageException();  
		}
		else
		{
			System.out.println("vote done");
		}
	}
	
	
	public static void main(String[] args) {
		
		int age = 13;
		
		try
		{
			checkEligbility(age);
		}
		catch(youngerageException e)
		{
			e.printStackTrace();  
		}  
		System.out.println("Gunjan Singh");
		
		
	}

}
