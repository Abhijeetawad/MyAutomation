package intermediate;

public class ErrorException {
	public static void main (String[]args) {
		
		System.out.println("Hello");
		int a = 10;
		int b = 0;
		
		try {
			System.out.println(a/b);
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			System.out.println("Abhijeet");
		}
		
		System.out.println("Thank you");
		
	}

}
