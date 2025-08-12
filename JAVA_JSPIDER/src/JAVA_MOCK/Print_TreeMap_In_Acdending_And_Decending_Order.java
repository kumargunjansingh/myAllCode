package JAVA_MOCK;
import java.util.*;

public class Print_TreeMap_In_Acdending_And_Decending_Order {  
	public static void main(String[] args)
	{

	  TreeMap<Integer,Integer> tm = new TreeMap();  
      tm.put(5,1);
      tm.put(3,12);   
      tm.put(2,10);
      tm.put(1,9);
      tm.put(10,4);                
      
      Set keys=tm.keySet();       
      
      for(Object key:keys)
      {
    	  Object value=tm.get(key);  
    	  System.out.println(value);
      }   
      
	
	}   
}          