package fileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadingDataFromFile_Using_BufferedReader {

	public static void main(String[] args)
	{
		
		BufferedReader ref = null;
		
		try
		{
			ref = new BufferedReader(new FileReader("c:/FILEIO/Demo.txt"));  
			String str = ref.readLine();
			
			while(str!=null)
			{
				System.out.println(str);
				str = ref.readLine(); 
			}
			
		}
		catch(IOException e)
		{
			e.printStackTrace();    
		}
		
		finally {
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
