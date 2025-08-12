package Object_Class;

class Numericdata
{
	private int value;
	
	Numericdata(int value)
	{
		this.value=value;  
	}
	
	public int hashCode()
	{
		return value;        
	}      
	
	public boolean equals(Object arg) 
	{
		return this.hashCode()==arg.hashCode();      
	}
	
}


public class Equals_Method_Ex2 {   
	public static void main(String[] args)  
	{
		
		System.out.println("main method started");  
		
		Numericdata data1 = new Numericdata(100); 
		Numericdata data2 = new Numericdata(100); 
		
		System.out.println(data1==data2);     // false  
		
		System.out.println(data1.equals(data2));  // true                
		
		
		
	}
}
