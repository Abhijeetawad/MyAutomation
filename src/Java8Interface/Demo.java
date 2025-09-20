package Java8Interface;

public interface Demo extends InterfaceA,InterfaceB {
	
	int a=30;  //because of interface a is public,static,final
	
	void test();  //because of interface method is public,static,final,abstract    
	
	
	static void sample()   //we can only write static method to complete body in interface
	{
	   System.out.println("static method");
	}
	
	public static void main(String[] args) {
		
		System.out.println(Demo.a);// Demo interface
		System.out.println(Demo.b);//InterfaceA
		System.out.println(Demo.c);//InterfaceB
		
	}

}


//we can not inherit interface to interface because so inherit in another class