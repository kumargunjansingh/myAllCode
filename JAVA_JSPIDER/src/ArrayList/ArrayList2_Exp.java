package ArrayList;
import java.nio.channels.Pipe.SourceChannel;
import java.util.*;

public class ArrayList2_Exp {

	public static void main(String[] args)
	{
		System.out.println("main method started");
		
		ArrayList numlist = new ArrayList(); 
		
		numlist.add(100); 
		numlist.add(500);
		numlist.add(400);
		numlist.add(200);
		
		int n = numlist.size();
		System.out.println("List size is "+n);
		
		System.out.println(numlist);
		
		System.out.println("removing an element"); 
		
		numlist.remove(new Integer(500));  
		n=numlist.size();  
		System.out.println("list size is: "+n);  
		System.out.println(numlist);
		
		
		System.out.println("main method ended"); 
		
		
		
	}
	
	
}
