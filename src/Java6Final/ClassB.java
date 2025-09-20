package Java6Final;

public class ClassB extends ClassA {
	
	
	public void Abhi()
	{
		System.out.println("Abhijeet2");
			
	}
	
	public void sample()
	{
		super.Abhi();
		this.Abhi();
		
	}
	
	
	public static void main(String[] args) {
		
		ClassB obj= new ClassB();
		obj.Abhi();
		
		System.out.println();
		obj.sample();
		
	}
	
	
	
	
	
	
}