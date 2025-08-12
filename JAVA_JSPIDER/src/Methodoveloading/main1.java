package Methodoveloading;



public class main1 {
	
	static void disp()
	{
		System.out.println("Gunjan Singh");  
	}

	static int disp(int x)
	{
		return 10;
	}
	
	static void disp(String s) 
	{
		
		System.out.println(s);
	} 
	
	static void disp(String s, int x)
	{
		System.out.println(s+" "+x);
		
	}  
	
	static void disp(int y,String x)
	{
		System.out.println(y+" "+x);
	}
	
	public static void main(String[] args)
	{
		main1 m = new main1();
		m.disp();
		disp("Gunjan"); 
		disp("Gunjan",10);  
		disp(10,"Gunjan");  
		
	}
}
