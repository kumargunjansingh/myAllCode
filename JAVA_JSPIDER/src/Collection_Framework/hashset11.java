package Collection_Framework;
import java.util.*;

public class hashset11 {
	public static void main(String[] args)
	{
		
		Hashtable ht = new Hashtable();  
		ht.put(1, 16);
		ht.put(15, "Anubhav");  
		ht.put(20, "krishna");
		
		Set keys = ht.keySet();
		for(Object key: keys) {
			Object name = ht.get(key);
			System.out.println(key + ":" + name);
		}
	}

}  