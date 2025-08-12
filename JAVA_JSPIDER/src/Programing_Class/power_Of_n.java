package Programing_Class;
import java.util.*;

public class power_Of_n {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no");
		int num = sc.nextInt();
		System.out.println("Enter the power");
		int p=sc.nextInt();
		int ans = 1;
		
		for(int i=1;i<=p;i++)
		{
			ans=ans*num;
		}
		System.out.println(ans);
		
	}

}
