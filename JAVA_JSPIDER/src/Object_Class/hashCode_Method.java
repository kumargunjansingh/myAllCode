package Object_Class;

class nu{
	
	int a=10;  
	
//	public int hashCode()
//	{
//		return 1001;  
//	}  
	
}

public class hashCode_Method { 
	public static void main(String[] args)  
	{
		System.out.println("main method started");  
		Object o1 = new Object(); 
		Object o2 = new Object();    
		
		int n1 = o1.hashCode();  
		int n2 = o2.hashCode();     
		
		System.out.println("HashCode Value of O1: "+ n1);
		System.out.println("HashCode Value of O2: "+ n1);  
		
		nu n = new nu();  
		int n3 = n.hashCode();
		System.out.println(n3);
		
		nu n9 = new nu();
		int n7 = n9.hashCode();  
		
		System.out.println(n7);
		
		System.out.println("main method ended");
		
		
		
		
	}

}  