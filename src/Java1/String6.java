package Java1;

public class String6 {
	public static void main(String[] args) {
		
		String s = "Arise";
		String s1=s.toUpperCase();
		System.out.println(s1);
		
		StringBuffer sb=new StringBuffer("Arise");    //mutable
		sb.reverse();
		System.out.println(sb);
		
		StringBuilder sbu=new StringBuilder("Pune");   //mutable
		sbu.reverse();
		System.out.println(sbu);
		
	}

}
