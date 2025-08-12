package Collection_Framework;
import java.util.*;

public class TreeSet2 {  
public static void main(String[] args)
{
	TreeSet ts = new TreeSet(new comparator());    
	ts.add(20);
	ts.add(10);    
	ts.add(30);                         
	ts.add(20);
	ts.add("Gunjan");
	
	
	for(Object t:ts)
	{
		System.out.println(t);
		
	}
	
	
	
}
}
