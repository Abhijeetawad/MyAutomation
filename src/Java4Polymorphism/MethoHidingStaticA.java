package Java4Polymorphism;

public class MethoHidingStaticA {
	//method hiding  overriding present only for non-static method
    int a=10;
	
	public int a1=20;
	
	public void Abhi1()
	{
		System.out.println("i am claasA method1");
	}
	public static void Abhi2()
	{
		System.out.println("I am ClassA method2");
	}
	public static void main(String[] args) {
		
		MethoHidingStaticA obj = new MethoHidingStaticA();
		System.out.println(obj.a);
		System.out.println(obj.a1);
		obj.Abhi1();
		MethoHidingStaticA.Abhi2();
		
	}

}
