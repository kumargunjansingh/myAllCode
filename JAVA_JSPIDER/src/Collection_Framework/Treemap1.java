package Collection_Framework;
import java.util.*;

public class Treemap1 {
public static void main(String[] args)  
{
	TreeMap tm = new TreeMap();  
	tm.put(11, "Ram");
	tm.put(2, 22);
	tm.put(10, "Anuj");  
	  
//	System.out.println(tm);   
	
	Set keys = tm.keySet();
	for(Object key: keys) {
		Object name = tm.get(key);
		System.out.println(key + ":" + name);         
	}

}
}
