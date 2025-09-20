package Java4Polymorphism;
//compile time polymorphism OR early binding
public class MethodOverloading {
	
	public void test()
	{
		System.out.println("zero argument");
	}
	
	public void test(int a)
	{
		System.out.println("int a argument");
	}
	
	public void test(String b)
	{
		System.out.println("int b argument");
	}
	
	public static void main(String[] args) {
		
		MethodOverloading obj = new MethodOverloading();
		obj.test();
		obj.test(2);
		obj.test("hi");		
	}

}
