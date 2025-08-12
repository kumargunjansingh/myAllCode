package OOPS_PROJECT;

import java.util.*;

//Java OOPs Project - Java Employee Payroll System Project 

abstract class Employee
{
	private String name;
	private int id;
	
	
	public Employee(String name,int id)
	{
		this.name=name;
		this.id=id;
	}
	
	public String getname()
	{
		 return name;
	}
	public int getId()
	{
		return id;  
	}
	
	abstract double calculateSalary();        
	
	public String toString()
	{
		return "name: "+name+" id:"+id+" Salary:"+calculateSalary();  
	}
	
}

class FullTimeEmployee extends Employee
{
	private double monthSalary;  
	
	public FullTimeEmployee(String name,int id,double monthlySalary)
	{
		super(name,id);  
		this.monthSalary=monthSalary;  
	}
	
	public double calculateSalary()
	{
		return monthSalary;  
	}
	
}

class PartTimeEmployee extends Employee                
{
	  private int hoursWorked;    
	  private double hourlyRate;
	  
	  public PartTimeEmployee(String name,int id,int hoursWorked,double hourlyRate)
	  {
		  super(name,id);
		  this.hoursWorked=hoursWorked;    
		  this.hourlyRate=hourlyRate;
	  }
	  
	  public double calculateSalary()
		{
			return  hoursWorked*hourlyRate;  
		}
	  }

class PayrollSystem
{
	 private ArrayList<Employee> employeeList= new ArrayList(); 
	
//	 PayrollSystem() 
//	{
//		employeeList = new ArrayList();  
//	}    
	
	public void addEmployee(Employee employee)
	{
		employeeList.add(employee);       
	}  
	
	public void removeEmployee(int id)
	{
		Employee employeeToRemove = null;  
		for(Employee employee:employeeList)
		{
			if(employee.getId()==id)
			{
				employeeToRemove = employee;
				break;
			}
		}
		if(employeeToRemove!=null)
		{
			employeeList.remove(employeeToRemove); 
		}
	}
	
	public void displayEmployees()
	{
		for(Employee employee:employeeList)
		{
			System.out.println(employee);
		}
	}
		
}

public class main {
	
	public static void main(String[] args)
	{
		PayrollSystem payrollsystem = new PayrollSystem();  
		FullTimeEmployee emp1 = new FullTimeEmployee("vikas",1,70000);
		PartTimeEmployee emp2 = new PartTimeEmployee("Alexander",2,40,100);  
		
		payrollsystem.addEmployee(emp1);
		payrollsystem.addEmployee(emp2);
		
		System.out.println("Initial Employee Details");
		payrollsystem.displayEmployees();
		
		System.out.println("Removing Employees");
		payrollsystem.removeEmployee(2);
		
		System.out.println("Remaining Employees Details");
		payrollsystem.displayEmployees();
		
		
	}
}
	
	
	
	
	
	
	
