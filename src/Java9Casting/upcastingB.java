package Java9Casting;

public class upcastingB extends upcastingA {
	
	public void Demo()
	{
		System.out.println("Method of classB");
	}
	
	public void test()
	{
		System.out.println("modified classA");
	}
	
	public static void main(String[] args) {
		
		upcastingA obj = new upcastingB();
		obj.test();
		obj.Hello();
		
	}

}
