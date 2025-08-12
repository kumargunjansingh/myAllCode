package Java_Program_Jspider;

public class pattern_4 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;i++)
			{
				if(i==1||j==1||i==5||j==5)
				{
					System.out.println("*"+" ");  
				}
				else {
					System.out.println(" " + " ");
				}
		}
			System.out.println();
	}
	}
}
