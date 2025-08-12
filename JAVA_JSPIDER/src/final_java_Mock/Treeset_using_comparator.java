package final_java_Mock;

import java.util.Iterator;
import java.util.TreeSet;

public class Treeset_using_comparator {  
public static void main(String[] args) {
	
	student14 s1 = new student14(5,"Gunjan");
	student14 s2 = new student14(4,"Ram");
	student14 s3 = new student14(1,"Sita");
	student14 s4 = new student14(2,"Shyam");
	student14 s5 = new student14(3,"Piyush"); 
	
	TreeSet ts = new TreeSet(new shortRollno()); 
	ts.add(s1);
	ts.add(s2);
	ts.add(s3);
	ts.add(s4);
	ts.add(s5);  
	
	Iterator itr = ts.iterator();
	
	while(itr.hasNext())
	{
		System.out.println(itr.next());
	}
	
	
	
}
}
