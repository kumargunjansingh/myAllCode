package fileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class deserialization {
	public static void main(String[] args) throws IOException,ClassNotFoundException
	{
		
		FileInputStream fs = new FileInputStream("c:/FILEIO/repo.txt");  
		ObjectInputStream os = new ObjectInputStream(fs);
		
		employee emp = (employee) os.readObject();  
		System.out.println(emp.eid);
		System.out.println(emp.ctc);
		fs.close();
		os.close();
		
		
		
	}

}
