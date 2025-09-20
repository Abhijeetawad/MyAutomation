package Java2Inheritance;

public class ClassC extends ClassB {
	
	protected int c=12;
	
	public int c1=22;
	
	public void cAbhi1()
	{
		System.out.println("i am claas C method1");
	}
	
	public static void cAbhi2()
	{
		System.out.println("I am Class C method2");
	}
	
	public static void main(String[] args)
	{ 
		ClassC obj=new ClassC();
		System.out.println(obj.c);
		System.out.println(obj.c1);
		obj.cAbhi1();
		ClassC.cAbhi2();
		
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
