package General;                         
class add
{
	add()
	{
		System.out.println("No adding");
	}
	add(int a,int b)
	{
	   int c = a + b;
	   System.out.println(c);
	}
	add(int a,int b,int c)               
	{                                      
		this(17,15);                             
		int d = a+b+c; 
		System.out.println(d);
	}
}                                         
      
public class constructor_channing {
	public static void main(String[] args)
	{
		add ad = new add(10,15,20);  
	}
}



