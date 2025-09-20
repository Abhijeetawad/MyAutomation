package Java1;

public class nestedIf {
	
	public static void main(String1[] args) {
		
		String location ="karve";
		int size= 5;
		int price = 90;
		
		if(location=="karve") 
		{
			System.out.println("correct location");
			if(size<=3)
			{
				System.out.println("correct flat size");
				if(price<=70)
				{
					System.out.println("lets check flat");
				}
				else
				{
					System.out.println("out of budget");
				}
			}
			else
			{
				System.out.println("flat size not suitable");
			}
			
			
		}
		else
		{
			System.out.println("location is not correct");
		}
		
	}

}
