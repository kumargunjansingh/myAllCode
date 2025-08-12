package JAVA_MOCK;

public class BBD_STUDENT {  
	
	int id;
	int rollno;
	String name;
	
	BBD_STUDENT(int id,int rollno,String name)   
	{
		this.id=id;  
		this.rollno=rollno;   
		this.name=name;  
	}
	
	public String toString()
	{
		return "id:"+id+" rollno:"+rollno+" name:"+name;  
	}

}
