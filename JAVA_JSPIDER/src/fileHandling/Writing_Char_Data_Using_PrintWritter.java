package fileHandling;

import java.io.IOException;
import java.io.PrintWriter;

public class Writing_Char_Data_Using_PrintWritter {
	public static void main(String[] args)
	{
		
		PrintWriter ref = null;
		
		try
		{
			ref = new PrintWriter("C:/FILEIO/Demo.txt");             
			ref.println("Karnataka"); 
			ref.println(100);  
			ref.println(6.78);  
			ref.println(true);  
			ref.flush();  
			System.out.println("write completed");
			
		}
		catch(IOException e)
		{
			e.printStackTrace();    
		}
		finally
		{
			ref.close();  
		}
		
		
	}

}
