package Java1;

public class String4 {
	
	public static void main(String[] args) {
		
		String s = "Arise Institute pune Maharashtra";
		
		int count=0;
		
		for(int i=s.length()-1;i>=0;i--)
		{
			if(s.charAt(i)==' ')
			{
				count++;
			}
			
			
		}
		System.out.print(count);
		
		
	}

}
