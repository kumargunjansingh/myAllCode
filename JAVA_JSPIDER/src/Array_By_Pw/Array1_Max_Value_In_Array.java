package Array_By_Pw;

public class Array1_Max_Value_In_Array {
public static void main(String[] args)
{
	int[] arr = {1,5,10,2};
	int max=0;
	for(int i=0;i<arr.length;i++)
	{
		if(max<arr[i])
		{
			max=arr[i];
		}
	}
	System.out.println(max);
}
	
}
