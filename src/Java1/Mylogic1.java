package Java1;

public class Mylogic1 {
	
	public static void main(String1[] args) {
		
		int a =90;
		int b=30;
		int c =30;
		
		
		if(a==b && b==c)
		{
			System.out.println("all are same");
		}
		
		else if(a==b && c>a)
		{
			System.out.println("c is greater");
		
		}
		else if(b==c && a>b)
		{
			System.out.println("a is greater");
		}
		
		else if(a==c && b>a)
		{
			System.out.println("b is greater");
		}
		
		
		else
		{
			if(a>b)
			{
				System.out.println("a is greater");
			}
			else if(b>c)
			{
				System.out.println("b is greater");
			}
			else
			{
				System.out.println("c is greater");
			}
			
		
		}
		
	}

}
