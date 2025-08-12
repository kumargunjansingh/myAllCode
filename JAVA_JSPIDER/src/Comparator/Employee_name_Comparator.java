package Comparator;
import java.util.*;

public class Employee_name_Comparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
	
		return o1.name.compareTo(o2.name);      
		
	}

}
