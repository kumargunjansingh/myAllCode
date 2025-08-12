package fileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class employee implements Serializable
{
	int eid;
	double ctc;  
}

public class Serialization {
 
	public static void main(String[] args)
	{
		
		employee emp = new employee();  
		emp.eid=101;
		emp.ctc=4.5;  
		
		
		try
		{
			
		
		FileOutputStream fos = new FileOutputStream("c:/FILEIO/repo.txt");    
		ObjectOutputStream oos = new ObjectOutputStream(fos);  
		
		
		oos.writeObject(emp);  
		}
		
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
		
		System.out.println("Serialization Completed");
		
		
	}
	
	 
}
