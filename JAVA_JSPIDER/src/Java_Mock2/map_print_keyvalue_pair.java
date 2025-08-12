package Java_Mock2;
import java.util.*;

public class map_print_keyvalue_pair {
	public static void main(String[] args)
	{
		
		TreeMap m = new TreeMap();  
		
		m.put(1, "Gunjan");
		m.put(2, "Munjan");
		m.put(3, "Kunjan");
		m.put(5, "Runjan");
		m.put(6, "Lunjan");
		
		Set key = m.keySet();  
		
		for(Object keys:key)
		{
			Object value = m.get(keys);
			System.out.println(keys+":"+value);
		}
		
	}

}
