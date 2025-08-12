package Comparable;
import java.util.*;  

public class Employee implements Comparable<Employee> {
	int id;
	String name;
	int salary;
	
	Employee(int id,String name,int salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;  
	}

	public String toString()
	{
		return id+" "+name+ " "+salary;     
		
	}

	@Override
	public int compareTo(Employee o) {
	
//		return this.id-o.id;  
		if(this.id>o.id)
		{
			return 1;
		}
		if(this.id<o.id)
		{
			return -1;
		}
		else
		{
			return 0;
		}
	}

}
