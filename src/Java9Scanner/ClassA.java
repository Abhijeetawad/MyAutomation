package Java9Scanner;
import java.util.Scanner;

public class ClassA {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter your pin");
		String pin = sc.nextLine();
		
		if(pin.equals("1234"))
		{
			System.out.println("please enter amount");
			int amount = sc.nextInt();
			
			if(amount%100==0)
			{
				System.out.println("collect your cash");
			}
			else
			{
				System.out.println("invalid amount try again");
			}
		}
		else
		{
			System.out.println("Invalid pin");
		}
		
		
		
	}

}
