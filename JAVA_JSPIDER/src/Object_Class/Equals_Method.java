package Object_Class;

class sum
{
	int a=10;
	
	public boolean equals(Object args)
	{
	    return this.hashCode()==args.hashCode();    
	}
	                                     
	public int hashCode()
	{
		return 1608;  
	}                                                                       
}


public class Equals_Method {  
	public static void main(String[] args)
	{                           
		sum s1 = new sum();  
		int n1 = s1.hashCode();
		System.out.println(n1);
		sum s2 = new sum();  
		int n2 = s2.hashCode();    
		System.out.println(n2);  
		boolean b = s1.equals(s2);  
		System.out.println(b);
		
	}
}     