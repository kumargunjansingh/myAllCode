package Inheritance;

public class Father { 
	
	long money = 100000000000L;
	private String girlfriend="mastani";
	private String car = "Rolls-Royle";
	
	void learn() { 
		System.out.println("java");        
	}
	
	private void gambling() {
		System.out.println("Gambling");
	}  
	
	private void Smoking() {
		System.out.println("American-Ciger");
	}
	
	private void drinking()
	{
		System.out.println("Red-level");
	
	}  
	
	public static void main(String[] args)
	{
		Father f1 = new Father();
		System.out.println(f1.girlfriend);  
		f1.gambling();    
	}
	
	
	
	
} 
