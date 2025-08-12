package final_java_Mock;

import java.util.HashMap;
import java.util.Set;

public class hashmap_using_generic {
	public static void main(String[] args)
	{
		
		HashMap<Integer, String> hm = new HashMap<Integer,String>();
		hm.put(1, "Gunjan");
		hm.put(2, "Piyush");
		hm.put(3, "Anubhav");
		hm.put(4, "Alok");
		 
		
		Set keys = hm.keySet();
		
		for(Object key:keys)
		{
			Object name = hm.get(key);
			System.out.println(key + ":" + name);
			
		}
		
		
	}

}
