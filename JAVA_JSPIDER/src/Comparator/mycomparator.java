package Comparator;
import java.util.*;
public class mycomparator implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Integer i1 = (Integer) o1;
		Integer i2 = (Integer) o2; 
		
		if(i1>i2)
		{
			return 1;
		}
		else if(i2>i1)
		{
			return -1;
		}
		else
		{
			return 0;
		}
		
//		return o1.compareTo(o2);    
		
	}
		
}
