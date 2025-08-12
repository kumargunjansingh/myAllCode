package final_java_Mock;

import java.util.Comparator;

public class shortRollno implements Comparator<student14>{

	@Override
	public int compare(student14 o1, student14 o2) {
		
		return o1.rollno-o2.rollno;  
		
	}

	
	

}
