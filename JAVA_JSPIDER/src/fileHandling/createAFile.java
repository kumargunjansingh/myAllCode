package fileHandling;

import java.io.File;
import java.io.IOException;

public class createAFile {
	public static void main(String[] args)
	{
		
		File ref = new File("c:/FILEIO/Demo.txt");
		boolean flag = ref.exists();  
		if(flag==false)
		{
			try
			{
				ref.createNewFile();
				System.out.println("File Created");
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}    
		}
		
	}

}
