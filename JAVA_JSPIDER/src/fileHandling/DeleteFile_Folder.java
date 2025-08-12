package fileHandling;

import java.io.File;

public class DeleteFile_Folder {
public static void main(String[] args)
{
	
	File ref = new File("c:/FILEIOGUNJAN");  
	boolean flag = ref.exists();
	if(flag==true)
	{
		ref.delete();    
		System.out.println("Deleted");
	}
	else
	{
		System.out.println("File/Folder does not exist");
	}
	
}
}
