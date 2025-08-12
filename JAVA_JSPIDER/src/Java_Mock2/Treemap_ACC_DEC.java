package Java_Mock2;

import java.util.Comparator;
import java.util.TreeMap;

public class Treemap_ACC_DEC {
  public static void main(String[] args) {
	TreeMap acceMap= new TreeMap();
	acceMap.put(1, "Ram");
	acceMap.put(12, "mohan");

	acceMap.put(14, "gunjan");

	acceMap.put(3, "Anubhav");
	
	System.out.println(acceMap);
	
	TreeMap desMap= new TreeMap(Comparator.reverseOrder());
	desMap.putAll(acceMap);
	System.out.println(desMap);

	
}

}
