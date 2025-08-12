package final_java_Mock;

import constructor_chaining.main;

class student
{
	int id;
	String name;
	
	student(int id,String name)
	{
		this.id=id;
		this.name=name;
	}

 
	public String toString()
	{
		return "id:"+this.id+" name:"+this.name;  
	}  
	
	@Override
	public int hashCode()
	{
		return 10001;
	}
	
	public boolean equals(student arg)
	{
		 return this.hashCode()==arg.hashCode();  			 
	}
}

public class override_tostr_eql_has {
	public static void main(String[] args) {
		
		student s1 = new student(12,"Gunjan");
		student s2 = new student(12,"Aman");
		
		System.out.println(s1);  
		System.out.println(s2);  
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(s1.equals(s2));
		
		
		
	}
}
