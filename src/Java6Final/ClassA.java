package Java6Final;

public class ClassA {       //public final class ClassA--cant extend final class too subclass
	
	
	public void Abhi()  //final public void Abhi() -method also can not override
	{
		System.out.println("Abhijeet1");
	}
	
	
	public static void main(String[] args) {
		
		 final int a=12;
		 System.out.println(a);
		 
		 //a=15;                // cannot reassign value in same method because of final
	}
}
