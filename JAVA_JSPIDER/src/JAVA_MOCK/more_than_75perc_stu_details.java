package JAVA_MOCK;
import java.util.*;  
public class more_than_75perc_stu_details {
public static void main(String[] args)
{
	student s1 = new student(1,"Gunjan",68);
	student s2 = new student(2,"Anubhav",78);  
	student s3 = new student(3,"Krishna",88);
	student s4 = new student(4,"Shubham",58);
	student s5 = new student(5,"Shivam",98);
	student s6 = new student(6,"piyush",48);   
	
	
	ArrayList<student> al = new ArrayList();   
	al.add(s1);
	al.add(s2);
	al.add(s3);
	al.add(s4);
	al.add(s5);
	al.add(s6);  
	
	for(student s:al)
	{
		if(s.per>75)
		{
			System.out.println(s);
		}
	}
}
}
