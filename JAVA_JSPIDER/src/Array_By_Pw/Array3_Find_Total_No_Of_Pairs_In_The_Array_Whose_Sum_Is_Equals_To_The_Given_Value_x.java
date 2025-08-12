package Array_By_Pw;

public class Array3_Find_Total_No_Of_Pairs_In_The_Array_Whose_Sum_Is_Equals_To_The_Given_Value_x {
public static void main(String[] args)
{
	
	int[] arr = {4,6,3,5,8,2};
	int tar=20;
	int count=0;
	
	for(int i=0;i<arr.length;i++)
	{
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[i]+arr[j]==tar)
			{
				count++;
			}
		}
		
	}
	
	System.out.println(count);
	
	
}
}
