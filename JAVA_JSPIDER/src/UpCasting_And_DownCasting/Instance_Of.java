package UpCasting_And_DownCasting;

import java.util.ArrayList;

public class Instance_Of {
	public static void main(String[] args)  
	{
		
		ArrayList ar = new ArrayList();  
		
		ar.add(12);
		ar.add("Gunjan");  
		ar.add(34);
		ar.add("Sita");
		ar.add("Malik");  
		
	     
		for(int i=0;i<ar.size();i++)
		{
			if(ar.get(i) instanceof Integer)
			{
				  System.out.println(ar.get(i));
			}
		}
		
		
		
		
		
	}


}
