package ArrayList;
import java.util.*;
import java.util.regex.Pattern; 
class emp 
{
	String name;
    double sal; 
    int id;
    
    emp(String arg1,double arg2,int arg3)
    {
    	this.name = arg1;
    	this.sal = arg2;
    	this.id = arg3; 
    }

//    void det()
//    {
//    	System.out.println("name: "+name+" sal: "+sal+" id: "+id);
//    }
    
    public String toString()
    {
    	return "Name:"+this.name+" Sal:"+this.sal+" Id:"+this.id; 
    }
}

public class ArrayListQues { 
	public static void main(String[] args)
	{
		
		emp e1 = new emp("Anubhav",2300.0,22);
		emp e2 = new emp("Ram",2400.0,23);
		emp e3 = new emp("Shayam",2500.0,24);  
		emp e4 = new emp("Gunjan",2600.0,25);     
		emp e5 = new emp("Krishna",2700.0,26); 

		 ArrayList al = new ArrayList();  		 
		 
		 al.add(e1); 
		 al.add(e2);
		 al.add(e3);  
		 al.add(e4);
		 al.add(e5);  
		 
		 String reg = "[Aa].*";  
		 
		 for (int i = 0; i < al.size(); i++) {
	            emp employee = (emp) al.get(i); // Cast to emp
	            if (Pattern.matches(reg, employee.name)) {     
	                System.out.println(employee);
	            }
	        }             		 
	}
}
