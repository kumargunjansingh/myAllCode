package JAVA_MOCK;
import java.util.*;

public class Map_Print_Key_Value_Pair {  

	public static void main(String[] args)
	{
		
		HashMap<Integer,String> mp = new HashMap();
//		mp.put(1, "Gunjan");  
//		mp.put(112, "Anubhav");         
//		mp.put(3, "Shivam");           
//		mp.put(14, "Piyush");  
//		mp.put(5, "Ankit");   
//		mp.put(6, "Shubham");   
		
		
		System.out.println("Print key and pair using for loop");
		
		Set keys = mp.keySet();         
		
		for(Object key:keys)
		{
			Object name=mp.get(key);
			System.out.println(key+":"+name);
//			System.out.println(key);
		}
		
		
	}
}
