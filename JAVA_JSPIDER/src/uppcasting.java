class bike{
	String model;
	int price;
	
	bike(String model,int price)
	{
		this.model=model;
		this.price=price;
	}
	
	void bikedetails()
	{
		System.out.println(this.model+" "+this.price);
	}
//public String toString() {
//		
//		return this.model+" "+this.price;
//		
//	}
	
}

class Employee
{
	String name;
	int salary;
	
	Employee(String name,int sal)
	{
		this.name=name;
		this.salary=salary;
	}
	void empdetails()
	{
		System.out.println(this.name+" "+this.salary);
	} 
	
//	public String toString() {
//		
//		return this.name+" "+this.salary;
//		
//	}
	    
}

public class uppcasting { 
	public static void main(String[] args)
	{
	
	bike b1 = new bike("splendor",95000);  
	bike b2 = new bike("Interceptor",385000); 
	bike b3 = new bike("R15",2250000);  
	
	Employee e1 = new Employee("Ramesh",45000);
	Employee e2 = new Employee("suresh",25000);
	Employee e3 = new Employee("Kamlesh",35000);  
	
	Object x[] = {b1,e1,b2,e2,b3,e3};  
	
//	Object a1 = x[i]; 
//
//	bike z1 = (bike) a1;
//	z1.bikedetails();
	
	for(int i=0;i<x.length;i++)
	{
		Object a = x[i];
		if(a instanceof bike)
		{
			bike z = (bike) a;   
			z.bikedetails();
		}
		else
		{
			Employee y = (Employee) a;  
			y.empdetails();
					
		}
	}
	
	
	
//	for(int i=0;i<x.length;i++)
//	{
//		System.out.println(x[i]);
//	}

}
}
