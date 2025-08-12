package Java_Program_Jspider;
  import java.util.*;
  
public class Sum_Of_Factor_exit_the_no {  
	public static void main(String[] args)	
	{
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the no.");
		int n = sc.nextInt();
		int sum = 0;
		
		for(int i=1;i<=n;i++)      
		{
			if(n%n==0&&n%i==0&&n%1==0)
			{
				System.out.println(i);
				sum= sum+i;
			}
			
		}
		System.out.println(sum);
	}

}
