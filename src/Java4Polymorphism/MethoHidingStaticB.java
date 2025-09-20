package Java4Polymorphism;

public class MethoHidingStaticB extends MethoHidingStaticA {
	
    int b=11;
	
	public int b1=21;
	//method hiding  overriding present only for non-static method
	public void Abhi1()
	{
		System.out.println("Method Overrided");
	}
	
	public static void Abhi2()
	{
		System.out.println("Method Overrided 2 nd");
	}
	
	public static void main(String[] args) {
		
		MethoHidingStaticB obj = new MethoHidingStaticB();
		obj.Abhi1();
		MethoHidingStaticB.Abhi2();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
