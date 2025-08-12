package Java_Program_Jspider;

public class Product_Of_Oddno {

	public static void main(String[] args) {
		long pro = 1;
		for(int i=1;i<=100;i++)
		{
			if(i%2!=0)
			{
				pro = pro*i;
			}
			
		}
		System.out.println(pro);
	}

}
