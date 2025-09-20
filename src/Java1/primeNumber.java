package Java1;

public class primeNumber {
	public static void main(String1[] args) {
		
		int a=31;
		int count=0;
		
		for(int i=2; i<a;i++)
		{
			if(a%i==0)
			{
				count++;
			}
			
		}
		if(count==0)
		{
			System.out.println("prime");
		}
		else
		{
			System.out.println("not prime");
		}
		
	}

}
