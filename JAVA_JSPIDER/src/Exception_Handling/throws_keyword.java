package Exception_Handling;  
class divide
{
	int a;
	int b;
	
	void dvd(int a,int b) throws Exception  
	{
       this.a=a;
       this.b=b;
       int c = a/b;
       System.out.println(c);       
	}
	
}

public class throws_keyword {  
	public static void main(String[] args)  
	{
		
		divide d = new divide();
		
		try
		{
		d.dvd(10,0);    
		}    
		catch(Exception e)
		{
			e.printStackTrace();  
		}
		
		System.out.println("Hello");
		
		
	}

}
