package Java1;

public class ObjectCreateNonStatic {
	
	public void abhijeet(){
		for(int i=1;i<=10;i++)
		{
			System.out.println(i*12);
		}
		System.out.println();
		
	}
	
	
	
	public static void abhijeet1()
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(i*13);
		}
		
		
	}
	public static void main(String1[] args) {
		
		ObjectCreateNonStatic obj = new ObjectCreateNonStatic();
		obj.abhijeet();
		
		abhijeet1();
		
		//ObjectCreateNonStatic.abhijeet1();
		
	

		
	}


}
