package ToString_Method;

public class ToString_Main_Method {
	public static void main(String[] args)
	{
		System.out.println("Main Method Started");     
		Object o1 = new Object();
		Object o2 = new Object();
		
		String s1 = o1.toString();
		String s2 =  o2.toString();
		System.out.println(s1);  
		System.out.println(s2);  
		System.out.println("----------------------------------");  
		Demo1 d1 = new Demo1();
		Demo1 d2 = new Demo1();                    
        String s3 = d1.toString();  
        String s4 = d1.toString();   
        System.out.println(s3);  
        System.out.println(s4);  
		
        
	}
	
}
