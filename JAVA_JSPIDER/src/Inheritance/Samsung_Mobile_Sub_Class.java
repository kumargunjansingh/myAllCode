package Inheritance;

public class Samsung_Mobile_Sub_Class extends Mobile_Super_Class{  
	
	Samsung_Mobile_Sub_Class(String m,String c,int p){
		this.model=m;  
		this.color=c;
		this.price=p;
	}  
	public static void main(String[] args)  
	{
		Samsung_Mobile_Sub_Class s1 = new Samsung_Mobile_Sub_Class("s24-ultra","Black",14200);
		s1.details();  
	}

}

