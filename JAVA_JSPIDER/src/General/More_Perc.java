package General;  
import java.util.*;


class student implements Comparable<student>
{
	int id;
	String name;
	int perc;
	
	student(int id,String name,int perc)  
	{
		this.id=id;
		this.name=name;
		this.perc=perc;   
	}
	
	public String toString()
	{
		return "id:"+id+" name:"+name+" perc:"+perc;    
	}

	@Override
	public int compareTo(student o) {
		
		return this.perc-o.perc;
	}
	
}

public class More_Perc {
public static void main(String[] args)
{
	
	student s1 = new student(12,"Gunjan",62);
	student s2 = new student(13,"Anubhav",63);
	student s3 = new student(14,"Krishna",64);   

	student[] arr = {s1,s2,s3};  
	
	  student topStudent = arr[0];      

      for (student student : arr) {
          if (student.perc > topStudent.perc) {
              topStudent = student;
          }
    	
      }

      System.out.println("Student with the highest percentage:");
      System.out.println(topStudent);      
	
}
}
