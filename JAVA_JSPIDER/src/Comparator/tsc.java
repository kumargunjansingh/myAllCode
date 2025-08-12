package Comparator;
import java.util.*;
public class tsc {
	public static void main(String[] args)
	{
		TreeSet ts = new TreeSet(new mycomparator());  
		ts.add(14);
		ts.add(4);
		ts.add(140);
		ts.add(104);
		ts.add(114);
		ts.add(204);
		
		System.out.println(ts);
	}

}
