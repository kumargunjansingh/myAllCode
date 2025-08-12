package JAVA_MOCK;    
import java.util.*;  

public class BBD_STUDENT_MAIN {
	public static void main(String[] args)
	{
		BBD_STUDENT bs1 = new BBD_STUDENT(1,20,"Gunjan");  
		BBD_STUDENT bs2 = new BBD_STUDENT(12,22,"Alok");  
		BBD_STUDENT bs3 = new BBD_STUDENT(3,10,"Priyanshu");  
		BBD_STUDENT bs4 = new BBD_STUDENT(4,18,"Sivansh");  
		BBD_STUDENT bs5 = new BBD_STUDENT(17,7,"Yash");  
		
		ArrayList<BBD_STUDENT> al = new ArrayList();  
		al.add(bs1);
		al.add(bs2);
		al.add(bs3);
		al.add(bs4); 
		al.add(bs5);  
		
		System.out.println("Sort the Data On The Basis Of Rollno");
		System.out.println("----------------------------------------");
		
		Collections.sort(al,new BBD_STU_ROLLNO_COMPARATOR());  
		
		for(BBD_STUDENT so:al)
		{
			System.out.println(so);     
		}
		
	}

}          
