package Java_Program_Jspider;
import java.util.*;  
public class Sunny_no {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a no.");
	int n = sc.nextInt(); 
	int sunny_no = n+1;
	int no=0;
	
	for(int i=1;i<=sunny_no;i++)
	{
		if(i*i==sunny_no)
		{
			no=i;
		}
	
	}
  
	if(no*no==sunny_no)
	{
		System.out.println("No is sunny no.");
	}
	else
	{
		System.out.println("No is not a sunny no.");
	}

	}

}
