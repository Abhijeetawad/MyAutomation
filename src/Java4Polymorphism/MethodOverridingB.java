package Java4Polymorphism;

public class MethodOverridingB extends MethodOverridingA {
	
    int b=11;
	
	public int b1=21;
	
	public void Abhi1()
	{
		System.out.println("Method Overrided");
	}
	
	public static void bAbhi2()
	{
		System.out.println("I am Class B method2");
	}
	
	public static void main(String[] args) {
		
		MethodOverridingB obj = new MethodOverridingB();
		obj.Abhi1();
		MethodOverridingB.bAbhi2();
		obj.Abhi2();
		
	}

}
