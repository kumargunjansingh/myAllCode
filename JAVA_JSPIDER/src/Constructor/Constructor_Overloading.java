package Constructor;

class applicationRegister{
	String username;
	long phoneno;
	String email;
	String password;
	
	applicationRegister(String arg1,String arg2,long arg3)
	{
		System.out.println("Register with username,password and phoneno");
		username = arg1;
		password = arg2;
		phoneno = arg3;
	}
	
	applicationRegister(String arg1,String arg2,String arg3)
	{
		System.out.println("Register with username,password and email");
		username = arg1;
		password = arg2;
		email= arg3; 
	}
	
	applicationRegister(String arg1,String arg2,String arg3,long arg4)  
	{
		System.out.println("Register with username,password email and phoneno");
		username = arg1;
		password = arg2;
		email = arg3;  
		phoneno = arg4;  
	}
	
	void disp()
	{
		System.out.println("username: "+username+"password: "+password+"phoneno: "+phoneno+"email: "+email);
	}
	
}

public class Constructor_Overloading {

	public static void main(String[] args)
	{
	  
		applicationRegister ar = new applicationRegister("Gunjan","India@1344",620294364);
		ar.disp();
		
		
	}
}
