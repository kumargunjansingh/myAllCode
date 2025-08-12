package Java_Program_Jspider;    
public class Prime_no_between_1_to_100 {

	public static void main(String[] args) { 
		int b = 0;
		int count=0;  
		 
		
		for(int i=2;i<=100;i++)
		{
		for(int j=2;j<=100;j++)
		{
			if(j%1==0&&j%j==0&&j%i!=0)  
			{
				System.out.println(j);
			}
		}
		}    
		 
		
	}
}


  