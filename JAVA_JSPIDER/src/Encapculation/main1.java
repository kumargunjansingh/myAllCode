package Encapculation;

class employee
{
	private int id;
	private String name;
	private double salary; 
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}        
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;  
	}
	public void setSalary(double salary) {
		this.salary = salary;
	} 

}  


public class main1 {
	public static void main(String[] args)  
	{
		
		employee ep = new employee();
		ep.setId(250);  
		ep.setName("Gunjan");  
		ep.setSalary(1000.00);

		System.out.println(ep.getId());
		System.out.println(ep.getName());  
		System.out.println(ep.getSalary());
		
		
		
	}

}
