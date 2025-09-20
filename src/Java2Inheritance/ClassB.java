package Java2Inheritance;

public class ClassB extends ClassA {
	
	int b=11;
	
	public int b1=21;
	
	public void bAbhi1()
	{
		System.out.println("i am claasB method1");
	}
	
	public static void bAbhi2()
	{
		System.out.println("I am Class B method2");
	}
	
	public static void main(String[] args)
	{ 
		ClassB obj=new ClassB();
		System.out.println(obj.b);
		System.out.println(obj.b1);
		obj.bAbhi1();
		ClassB.bAbhi2();
		
		
		System.out.println(obj.a);
		System.out.println(obj.a1);
		obj.Abhi1();
		ClassA.Abhi2();
		
		
		
		
	}

}
