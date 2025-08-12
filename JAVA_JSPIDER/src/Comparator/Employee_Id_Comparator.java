package Comparator;
import java.util.*;

public class Employee_Id_Comparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		
		return o1.id-o2.id;    
//		if(o1.id>o2.id)
//		{
//			return 1;
//		}
//		else if(o1.id<o2.id)
//		{
//			return -1;
//		}
//		else
//		{
//			return 0;        
//		}
		
	}

}
