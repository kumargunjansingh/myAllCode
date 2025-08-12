package fileHandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Writing_Char_Data_Using_BufferedWriter {  
	
	public static void main(String[] args)
	{
		BufferedWriter ref = null;  
		try
		{ 
			ref = new BufferedWriter(new FileWriter("c:/FILEIO/Demo.txt"));   
			ref.write("Bangalore");
			ref.newLine();
			ref.write("Chennai"); 
			ref.newLine(); 
			ref.write("Delhi");
			ref.newLine();
			ref.write("Dhanbad");   
			ref.newLine();  
			ref.write(97); 
			ref.newLine();  
			char[] ch = {'j','a','v','a'};  
			ref.write(ch);  
			ref.flush();  
			System.out.println("Write Completed");
		} 
		catch(IOException e)
		{
			e.printStackTrace();  
		}
		
		finally
		{
			try { 
				ref.close();                     
			}  
			catch(IOException e)
			{
				e.printStackTrace();    
			}
		} 
		
	}

}
