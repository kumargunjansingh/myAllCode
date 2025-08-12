package fileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class Writing_Char_Data_Using_fileWriter {
	public static void main(String[] args)
	{
		FileWriter ref = null;  
		
		try
		{
			ref = new FileWriter("c:FILEIO/Demo.txt");    
			ref.write("Java");
			ref.write("\n");   
			ref.write("SQL");  
			ref.write("\n"); 
			ref.write("WEB");
			ref.write("\n"); 
			ref.write("DSA");
			ref.write("\n"); 
			ref.write(65);  
			ref.write("\n"); 
			
			char[] ch = {'j','s','p','i','d','e','r','s'};    
			ref.write(ch); 
			ref.flush();
			System.out.println("Write Complete");
		}
		catch(IOException e)
		{
			e.printStackTrace();  
		}
		finally
		{
			try
			{
				ref.close();  
			}
			catch(IOException e)
			{
				e.printStackTrace();  
			}
		}
		
		
	}

}
