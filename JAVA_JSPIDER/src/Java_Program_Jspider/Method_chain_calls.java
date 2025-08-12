package Java_Program_Jspider;

public class Method_chain_calls {
	
	public static void testmethod1()
	{
		System.out.println("running testmethod1() body....");
	}
	
	public static void testmethod2()
	{
		System.out.println("testmethod2() started");  
	    testmethod1();  
		System.out.println("testmethod2() ended");
	}


	public static void main(String[] args) {
		
		
		System.out.println("main method started...");  
		testmethod2();
		System.out.println("main method ended");
  
	}

}
