package Object_Class;

class Employee{
	int id;
	String name;  
	double salary;  
	
	Employee(int id,String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;   
	}  
	
	public String toString()  
	{  
		return "Id: "+this.id+"Name: "+this.name+"Salary: "+this.salary;      
	}
}


public class ToStringMethod2 {
public static void main(String[] args)  
{
	      
	System.out.println("main method started");  
	Employee e1 = new Employee(2314,"Ankit",45000.00);  
	Employee e2 = new Employee(2315,"Gunjan",55000.00);    
	
	System.out.println(e1);  
	System.out.println(e2);  
	
	System.out.println("main method ended");
	
	
}
}
