import java.util.Objects;

class c3{
	int a;
	void horn()
	{
		System.out.println("Horn......");
	}
	@Override
	public int hashCode() {
		return 7895;
	}
	@Override
	public boolean equals(Object obj) {
		return this.hashCode()==obj.hashCode();   
	}
	
	
}

public class heee {
 public static void main(String[] args)
 {
	 
	 c3 c1 = new c3();
	int n1 = c1.hashCode();
	 System.out.println(n1);
	 
	 c3 c2 = new c3();
		int n2 = c2.hashCode();
		 System.out.println(n2);
		 
		 System.out.println(c1.equals(c2));
		 
		 
		 
		 
 }

}
