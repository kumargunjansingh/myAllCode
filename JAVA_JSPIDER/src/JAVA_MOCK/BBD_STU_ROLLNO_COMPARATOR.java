package JAVA_MOCK;

import java.util.Comparator;

public class BBD_STU_ROLLNO_COMPARATOR implements Comparator<BBD_STUDENT> {

	@Override
	public int compare(BBD_STUDENT o1, BBD_STUDENT o2) {
		
		return o1.rollno-o2.rollno;     
	}

}
