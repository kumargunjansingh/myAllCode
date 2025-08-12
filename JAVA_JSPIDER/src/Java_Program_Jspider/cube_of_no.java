package Java_Program_Jspider;
import java.util.*;
public class cube_of_no {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.");   
		int n = sc.nextInt();
	    int cube = 1;          
	   

//	  cube = n*n*n;
//	  System.out.println(cube);           
		
		for(int i=1;i<=3;i++)
		{
			
			cube = cube *n;
		}
		    
	  System.out.println(cube);                
//		          
		
	}

}