package Java1;

public class String1 {
	public static void main(String[] args) {
		
		String s = "Hi Everyone";
		String i = "Hi everyone";
		//char c=s.charAt(3);
		System.out.println(s.charAt(8));
		System.out.println(s.length());
		
		System.out.println(s.contains(i));
		System.out.println(s.equals(i));
		System.out.println(s.equalsIgnoreCase(i));
		
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
		System.out.println(s.substring(3));
		System.out.println(s);   //Immutable not change
		
		System.out.println(s.concat(" pune"));
		System.out.println(s.concat(i));
		System.out.println(s.concat(" "+i));
	}

}
