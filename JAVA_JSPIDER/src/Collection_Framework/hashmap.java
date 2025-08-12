package Collection_Framework;
import java.util.*;

public class hashmap {
	public static void main(String[] args)
	{
		
		HashMap hm = new HashMap();  
		hm.put(1, "Gunjan");   
		hm.put(2, 22);  
		hm.put(3, "Anubhav");       
		
		System.out.println(hm);
 
		Set keys = hm.keySet();
		System.out.println(keys);  
		for(Object key: keys) {  
			Object name = hm.get(key);
			System.out.println(key + ":" + name);
		}
	}
}         