package ArrayList;
import java.util.*;  

public class ArrayList8_Exp {
	public static void main(String[] args) {
		
		System.out.println("-------------");
		
		ArrayList<String> strList = new ArrayList<String>();  
		
		strList.add("test");
		strList.add("demo");
		strList.add("sample");
		strList.add("run");
		strList.add("execute"); 
		
		String [] str = (String[]) strList.toArray();
		
		int[] intarr = {10,20,30,40,50};  
		
		List numList = Arrays.asList(intarr);
		
		System.out.println("------------");
		
		
		
	}

}
