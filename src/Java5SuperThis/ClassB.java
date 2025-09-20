package Java5SuperThis;

public class ClassB extends ClassA {
	
	public void Abhi1()
	{
		System.out.println("classB method1");
	}
	
	public void sample()
	{
		super.Abhi1();
		this.Abhi1();
	}
	
	 public static void main(String[] args) {
		
		 ClassB obj = new ClassB();   //USING CLASSB object we cannot call classA method directly so use super keyword
		 obj.Abhi1();
		 
		 System.out.println();
		 obj.sample();//ClassA method call using super	 
	}
}
