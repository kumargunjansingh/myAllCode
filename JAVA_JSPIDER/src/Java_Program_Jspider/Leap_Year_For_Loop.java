package Java_Program_Jspider;
import java.util.*;

public final class Leap_Year_For_Loop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the year");
	    int year = sc.nextInt();

		  if((year%400==0 && year%100f==0)||(year%4==0))
		  {
			  System.out.println("leap year");
		  }
		  else      
		  {
			  System.out.println("not leap year");
		  }     
	}

}
  

    