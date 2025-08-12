package Equals_Method;

public class Equals_Method_Object {

public static void main(String[] args) {
		
		NumericData data1 = new NumericData(100);
		NumericData data2 = new NumericData(100); 
		

	   System.out.println(data1==data2); 
	   
	   System.out.println(data1.equals(data2)); 
	
	}
	
}
