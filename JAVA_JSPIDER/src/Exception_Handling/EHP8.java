package Exception_Handling;

public class EHP8 {
    public static void main(String[] args)
    {
    	try {
    		System.out.println(100/0);  
    		int a[] = {}; 
    		System.out.println(a[2]);  
    		System.out.println("Try-Block");
    	}
    	catch(ArithmeticException e)
    	{
    		System.out.println("Arithmetic Exception");
    	}   
    	
    	catch(ArrayIndexOutOfBoundsException e)  
		{
			System.out.println("ArrayIndex Exception");
		}
    
    	catch(Throwable e)
    	{
    		System.out.println("There is exception");           
    	}
    	
    }
	
	
}
