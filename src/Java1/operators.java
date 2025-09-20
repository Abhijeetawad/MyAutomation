package Java1;

public class operators {
	public static void main(String1[] args) {
		
		//Arithmatic operator
		int a=10;
		int b=3;
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);  //reminder "mod operator"
		
		//Relational operator
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		//logical operators
		
		int price =10;
		int seat = 4;
		
		//logical AND
		System.out.println(price==10 && seat!=4);
		System.out.println(price==10 && seat==4);
		System.out.println(price<=10 && seat>=4);
		
		
		//logical OR
		System.out.println(price==10 || seat!=4);
		System.out.println(price<=10 || seat>=4);
		
		
		
	}

}
