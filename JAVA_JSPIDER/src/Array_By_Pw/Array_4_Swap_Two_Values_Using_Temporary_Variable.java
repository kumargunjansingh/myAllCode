package Array_By_Pw;

public class Array_4_Swap_Two_Values_Using_Temporary_Variable {
	
	static void swapTwovalue(int a,int b)
	{
		
		
		 a=a+b;
		 b=a-b;
		 a=a-b;
		 
		 System.out.println(a);
		 System.out.println(b);
	}
	

	public static void main(String[] args)
	{
		
		int a=70;
		int b=20;
		
		swapTwovalue(a,b);
		
		
		
	}
	
}
