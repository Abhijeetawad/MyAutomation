package Java3Inheritance;

import Java2Inheritance.ClassA;
import Java2Inheritance.ClassB;
import Java2Inheritance.ClassC;

public class ClassD extends ClassC {
	
	int d=13;
	
	public int d1=23;
	
	public void dAbhi1()
	{
		System.out.println("i am claas D method1");
	}
	
	public static void dAbhi2()
	{
		System.out.println("I am Class D method2");
	}
	
	public static void main(String[] args)
	{ 
		ClassD obj=new ClassD();
		System.out.println(obj.d);
		System.out.println(obj.d1);
		obj.dAbhi1();
		ClassD.dAbhi2();
		
		System.out.println(obj.c);   //variable is default so accessible only in package need to public protected
		System.out.println(obj.c1);
		obj.cAbhi1();
		ClassC.cAbhi2();
		
		//System.out.println(obj.b);
		System.out.println(obj.b1);
		obj.bAbhi1();
		ClassB.bAbhi2();
		
		
		//System.out.println(obj.a);
		System.out.println(obj.a1);
		obj.Abhi1();
		ClassA.Abhi2();
		
		
		
		
	}

}
