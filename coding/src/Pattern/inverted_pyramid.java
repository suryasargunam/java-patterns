package Pattern;

public class inverted_pyramid {
	public static void main(String args[]) {
		

		        int n = 5;

		        for (int row = 1; row <= n; row++) {

		            // print spaces
		            for (int space = 1; space < row ; space++) {
		                System.out.print(" ");
		            }

		            // print stars
		            for (int star = 1; star <= n  ; star++) {
		                System.out.print("*");
		            }

		            // move to next line
		            System.out.println();
		        }
		    }
		

		
	}


