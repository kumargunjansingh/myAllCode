package Collection_Framework; 
import java.util.*;

public class Vector1 {  
	public static void main(String[] args)
	{
		
		Vector v1 = new Vector();  
		v1.add(100);  
		v1.add("Gunjan");
		v1.add(20);
		
		System.out.println(v1);
		
		Iterator itr = v1.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		
	}

}
