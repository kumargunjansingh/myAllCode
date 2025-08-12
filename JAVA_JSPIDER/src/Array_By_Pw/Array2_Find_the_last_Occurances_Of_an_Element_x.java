package Array_By_Pw;

public class Array2_Find_the_last_Occurances_Of_an_Element_x {
public static void main(String[] args)
{
	int[] arr = {5,1,15,3,4,3,15,7};
	int x = 3;
	int lo=0;
	
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]==x)
		{
			lo=i;
		}
	}
	System.out.println(lo);  
	
}
}
