package Java2Inheritance;

public class ClassA {
	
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
	
	public static void main(String[] args)
	{ 
		ClassA obj =new ClassA(); 
		System.out.println(obj.a);
		System.out.println(obj.a1);
		obj.Abhi1();
		ClassA.Abhi2();
		
	}

}
