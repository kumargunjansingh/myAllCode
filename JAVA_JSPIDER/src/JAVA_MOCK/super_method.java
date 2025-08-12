package JAVA_MOCK;

class vehical
{
	int num;
	String color;
	String name;
	
	vehical()
	{
		System.out.println("cc");
	}
	
	vehical(int num,String color,String name)
	{
		this.num=num;
		this.color=color;
		this.name=name;  
	} 
	
}

class car extends vehical
{
	car(int num,String color,String name)
	{
		super(num,color,name);  
	}
	car()
	{
		
		super();    
		System.out.println("hello");
		 	}
	
	public String toString()
	{
		return "num:"+num+" color:"+color+" name:"+name;
	}
	
}

public class super_method {  
	public static void main(String[] args)
	{
	car c1 = new car(1207,"Black","BMW");
    car c2 = new car();	
	System.out.println(c2);
}
}
