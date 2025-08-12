package Comparable;
import java.util.*;  
import java.util.Collections;


public class Employee_Comparable_Id  {
	public static void main(String[] args)  
	{
		
		Employee e1 = new Employee(10,"Gunjan",12000);    
		Employee e2 = new Employee(31,"Anubhav",13000); 
		Employee e3 = new Employee(11,"Ankit",14000); 
		Employee e4 = new Employee(21,"Krishna",15000); 
		
		ArrayList<Employee> EmployeeList = new ArrayList<Employee>();         
		EmployeeList.add(e1);  
		EmployeeList.add(e2);              
		EmployeeList.add(e3);    
		EmployeeList.add(e4);      
		
		System.out.println("Employee Details"); 
		System.out.println(String.join("", java.util.Collections.nCopies(25, "_")));  
		System.out.println("ID\tName\tsalary");	      
	    System.out.println(String.join("", java.util.Collections.nCopies(25, "_")));   
	    
	    for(Employee details : EmployeeList)
		{
			System.out.println(details.id+"\t"+details.name+"\t"+details.salary);  
		}  
	    
	    System.out.println();  
	    System.out.println();  
	    
	    Collections.sort(EmployeeList);    
	    
	    System.out.println("Shorting Based On id"); 
		System.out.println(String.join("", java.util.Collections.nCopies(25, "_")));  
		System.out.println("ID\tName\tsalary");	      
	    System.out.println(String.join("", java.util.Collections.nCopies(25, "_")));   
	    
	    for(Employee details : EmployeeList)
		{
			System.out.println(details.id+"\t"+details.name+"\t"+details.salary);
//	    	System.out.println(details);
		}  
	    
	    
		
		
	}

}
