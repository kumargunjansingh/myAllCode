package JAVA_MOCK;

public class student {

	int id;
	String name;
	int per;
	
	student(int id,String name,int per)
	{
		this.id=id;
		this.name=name;
		this.per=per;
	}
	
	public String toString()
	{
		return "id:"+id+" name:"+name+" per:"+per;  
	}
}
