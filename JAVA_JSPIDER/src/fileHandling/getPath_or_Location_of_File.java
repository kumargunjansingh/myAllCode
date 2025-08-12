package fileHandling;

import java.io.File;

public class getPath_or_Location_of_File {  
	public static void main(String[] args)
	{
		
		File ref = new File("c:/FILEIO/Demo.txt");
		boolean flag = ref.exists();
		
		if(flag==true)
		{
			System.out.println("Location:"+ref.getAbsolutePath());        
			System.out.println("Length:"+ref.length());  
		}
		else
		{
			System.out.println("File Not Found");
		}
		
		
	}

}
