package Wrapper_Class;

public class wr_cl {
	public static void main(String[] args)  
	{
		
		System.out.println("main method started");  
		
//		Boxing Operation
		Integer i1 = new Integer(100);    
		Integer i2 = new Integer(200);  
		
		System.out.println(i1);  
		System.out.println(i2);
		
//     UnBoxing Operation  
		
		int n1 = i1.intValue();    
		int n2 = i2.intValue();  
		
//		Auto-Boxing Operation

		Integer l1 = 100;  
	
//		Auto-UnBoxing Operation  
		
		int m1 = l1;     
		
		
		
		
		
		
	}

}
