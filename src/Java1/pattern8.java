package Java1;

public class pattern8 {
	public static void main(String1[] args) 
	{
	    int n =4;
	    
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=i-1;j++)
			{
				System.out.print(" ");
			}
			for(int j=1;j<=2*(n-i)+1;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
