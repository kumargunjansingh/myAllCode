package fileHandling;

import java.io.File;

public class isFile_isDirectory_Method {
	public static void main(String[] args)
	{
		
		File ref = new File("c:/FILEIO");  
		boolean flag = ref.exists();  
		
		if(flag==true)
		{
			String[] arr = ref.list(); 
			for(int i=0;i<arr.length;i++)
			{
				File obj = new File(ref,arr[i]);  
	  			
				if(obj.isFile()==true)
				{
					System.out.println(arr[i]);
				}
				
			}
		}
		else
		{
			System.out.println("Invalid Location");
		}
		
		System.out.println("End");
	}

}
