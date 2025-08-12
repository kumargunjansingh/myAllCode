package Exception_Handling;

public class EHP3 {

	public static void main(String[] args) {
		
		System.out.println("program Started");  
		try {
			System.out.println("try-Started");  
			System.out.println(100/0);  
			System.out.println("Try-Ended");
		}
       catch(ArithmeticException e) 
		{
    	   System.out.println("Divide By Zero");
		} 
		System.out.println("Program-Ended");
		
		
		
	}

}
