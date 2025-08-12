package JAVA_MOCK;
import java.util.*;
public class Third_largest_sal_Emp_Details {
public static void main(String[] args)  
{
	Employee e1 = new Employee(11,"gunjan",2000);
	Employee e2 = new Employee(122,"Shyam",3000);
	Employee e3 = new Employee(22,"Ravi",1200);
	Employee e4 = new Employee(20,"Dinesh",800);
	Employee e5 = new Employee(2,"Satyam",20000);
	Employee e6 = new Employee(27,"Anubhav",1080);
	Employee e7 = new Employee(12,"Krishna",12000);
	
	ArrayList<Employee> al = new ArrayList();
	al.add(e1);
	al.add(e2);
	al.add(e3);
	al.add(e4);
	al.add(e5);  
	al.add(e6);
	al.add(e7);
	
	System.out.println("------------------------------------------------------");
	
	for(Employee e:al)
	{
		System.out.println(e);                                                               
	}
	
	System.out.println("------------------------------------------------------");
	System.out.println("After Shorting");
	
	Collections.sort(al, new salary());
	
	for(Employee e:al)
	{
		System.out.println(e);   
	}
	
	System.out.println("------------------------------------------------------");
	 
      System.out.println("Employee with 3rd Highest Salary:");  
	
	  System.out.println(al.get(2));  

	
}
}                                    