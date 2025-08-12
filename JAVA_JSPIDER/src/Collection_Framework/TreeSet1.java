package Collection_Framework;
import java.util.*;


public class TreeSet1 {

	public static void main(String[] args)
	{
		TreeSet<Integer> ts = new TreeSet<Integer>(); 
		
		
//		ts.add(null);
		ts.add(100);
		ts.add(20);
		ts.add(12);
		ts.add(54);
		ts.add(9);  
		ts.add(65);
//		ts.add(null);
		

		
		System.out.println("Set Size: "+ ts.size());  
		System.out.println(ts);  
		
		System.out.println("Using Enhance For Loop");    
		
		for(Integer element:ts)
		{
			System.out.println(element);
		}
		
	}
	
	
}
