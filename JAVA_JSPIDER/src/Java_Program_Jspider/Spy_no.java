package Java_Program_Jspider;
import java.util.*; 

public class Spy_no {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the no.");
		int n = sc.nextInt();   
		int pro=1;
		int sum=0;
		int b=0;
		while(n!=0) 
		{
			b=n%10;
			n=n/10;  
			
			pro = pro*b;
			sum = sum+b;
		}
		System.out.println("product of no.");
		System.out.println(pro);
		System.out.println("sum of no.");
		System.out.println(sum);
		
		if(pro==sum)
		{
		  System.out.println("no is spy no.");
		}
		else
		{
			System.out.println("no is not spy no");
		}

	}

}
