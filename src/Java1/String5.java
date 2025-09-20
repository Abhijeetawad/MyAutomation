package Java1;

public class String5 {
	//string reverse and uppercase
	
	public static void main(String[] args) {
		
		String s = "Arise Institute pune Maharashtra";
		
		s= s.toUpperCase();
		
		for(int i=s.length()-1;i>=0;i--)
		{
			
			System.out.print(s.charAt(i));	
		}
		
	}

}
