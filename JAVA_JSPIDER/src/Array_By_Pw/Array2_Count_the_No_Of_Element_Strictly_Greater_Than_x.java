package Array_By_Pw;

public class Array2_Count_the_No_Of_Element_Strictly_Greater_Than_x {
public static void main(String[] args)
{
	int[] arr= {1,2,21,34,28,43};
	int x = 28;  
	int count=0;
	
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]>x)
		{
			count++;
		}
	}
	System.out.println(count);
}
}
