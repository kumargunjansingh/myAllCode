package UpCasting_And_DownCasting;


class ParentClass01 {
	
	int a = 10;
	static int b = 20;
	
	ParentClass01(){
		System.out.println("Inside ParentClass Constructor.");
	}
	
	void methodExample() {
		System.out.println("Inside Parent Class Instance Method.");
	}
	
	static void staticMethodExample() {
		System.out.println("Inside Parent Class Static Method.");
	}
}




public class ChildExample01 extends ParentClass01 {

	
	int a = 30;
	static int b = 40;
	
	ChildExample01(){
		System.out.println("Inside ChildClass Constructor.");		
	}
	
	void methodExample() {
		System.out.println("Inside Child Class Instance Method.");
	}
	
	static void staticMethodExample() {
		System.out.println("Inside Child Class Static Method.");
	}
	
	public static void main(String[] args) {
		
		ParentClass01 objOne = new ParentClass01();	  //ParentClass Reference and ParentClass Object
		
		System.out.println(objOne.a);
		System.out.println(objOne.b);

		objOne.methodExample();
		objOne.staticMethodExample();
		
		System.out.println("-----------------------------------------------------");
		
		ParentClass01 objTwo = new ChildExample01();  //ParentClass Reference and ChildClass Object
		
		System.out.println(objTwo.a);
		System.out.println(objTwo.b);
		objTwo.methodExample();
		objTwo.staticMethodExample();
	}
}


	
	

