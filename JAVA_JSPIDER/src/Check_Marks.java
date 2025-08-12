
public class Check_Marks {
	public static void main(String[] args) {
		int p=77;
		int c=78;
		int m=98;
		int o=52;
		float per;
		int res;
		if(p>=35&&c>=5&&m>=35&&o>=35) {
		 res=p+c+m+o;
			 per=res/400.0f*100;
		

			if(per>=35&&per<60) {
				System.out.println("Second class");
			}
			if(per>=60&&per<80) {
				System.out.println("First class");
			}
			if(per>=80&&per<100) {
				System.out.println("Distinction");
			}
		}
		else
		{
			System.out.println("FAIL");
		}
		}
		
	}


