package Method_Overriding;

class mg{
	private String name;
	private int age;
	
	mg(String name,int age )
	{
		this.name=name;
		this.age=age;
	} 
	
	void details()
	{
		System.out.println(name);
		System.out.println(age);
	}
	
	
}

public class Gun {
public static void main(String[] args)
{
	mg m = new mg("Ashu",22); 
	m.details();
	
}
}
