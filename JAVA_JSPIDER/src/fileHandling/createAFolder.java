package fileHandling;

import java.io.File;

public class createAFolder {
	public static void main(String[] args)
	{
		
		File ref = new File("c:/FILEIOGUNJAN");  
		boolean flag = ref.exists();
		if(flag==false)
		{
			ref.mkdir();  
			System.out.println("Folder/Directory Create");
		}
		else
		{
			System.out.println("Folder already exits");
		}
		
		
	}

}
