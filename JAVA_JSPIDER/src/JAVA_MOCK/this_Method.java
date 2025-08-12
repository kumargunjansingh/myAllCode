package JAVA_MOCK;
class sum
{
//	sum(int a,int b)
//	{
//		
//		int c = a+b;
//		System.out.println(c);
//		
//	}
//	
//	sum(int a,int b,int c)
//	{
//		this(1,3);
//		int d = a+b+c;
//		System.out.println(d);
//		
//		
//	}
	
	sum()
	{
		System.out.println("Hello......");
	}
	
	sum(int a,int b)
	{
		this();
		int c = a+b; 
		System.out.println(c);
		
	}
}


public class this_Method {
	public static void main(String[] args)
	{
		sum s1 = new sum(1,5);  
//		sum s = new sum(2,4,1);
		
		
	}
	

}
