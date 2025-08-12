package Java_Mock2;

import java.util.Comparator;

public class List_Dec implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		
		Integer n1 = (Integer) o1;
		Integer n2 = (Integer) o2;
		
		return n2-n1;       
	}

}
