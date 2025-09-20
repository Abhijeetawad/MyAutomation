package Java1;

public class pattern {
	public static void main(String1[] args) {
		
		int rows = 5;

        for(int a = 1; a <= rows; a++) { 
            // Print spaces before stars
            for(int space = 1; space <= rows - a; space++) {
                System.out.print(" ");
            }

            // Print stars for pyramid
            for(int star = 1; star <= (2 * a - 1); star++) {
                System.out.print("*");
            }

            // Move to next line
            System.out.println();
        }
    }
}
