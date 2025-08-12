package General;
import java.util.*;

public class linkedhashset_Count_String_Double {
	public static void main(String[] args)
	{
		
		LinkedHashSet lhs = new LinkedHashSet();  
		
		lhs.add("Gunjan");
		lhs.add(23.23);
		lhs.add(12);
		lhs.add("Ram");
		lhs.add(33.23);
		lhs.add(124);
		lhs.add("Shyam");
		lhs.add(27.23);
		lhs.add(125);
		lhs.add("Anubhav");
		lhs.add(237.23);
		lhs.add(127);
		lhs.add(217.23);
		
		int StringCount = 0;
		int DoubleCount = 0;
		
		for(Object lh:lhs)
		{
			if(lh instanceof String)
			{
				StringCount++;
				DoubleCount++;
				
			}
			
		}
		
		for(Object lh:lhs)
		{
			
			if(lh instanceof Double)
			{
				DoubleCount++;
				System.out.println(lh);
			}
			
		}
		
		System.out.println("No of String Count");
		System.out.println(StringCount);
		System.out.println("No of Double Count");
		System.out.println(DoubleCount);   
			
	}

}
