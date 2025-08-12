package final_java_Mock;

import java.util.HashMap;
import java.util.Set;

class car
{
	int no;
	String name;
	
	car(int no,String name)
	{
		this.no=no;
		this.name=name;  
	}
	
	public String toString()
	{
		return "no:"+no+" name:"+name;  
	}
}


public class hashmap_using_generic2 {
	public static void main(String[] args) {
		
		car c1 = new car(12,"swift");
		car c2 = new car(15,"alto");
		car c3 = new car(13,"TUV");
		
		HashMap<Integer, car> hm = new HashMap<Integer, car>();
		
		hm.put(1, c1);
		hm.put(2, c2);
		hm.put(3, c3); 
		
		Set keys = hm.keySet();
		
		for(Object key:keys)
		{
			Object name = hm.get(key);
			System.out.println(key + ":" + name);
		}
		
		
		
	}
}