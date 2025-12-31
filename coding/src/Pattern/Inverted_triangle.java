package Pattern;

public class Inverted_triangle {
    public static void main(String args[]) {

        for(int row = 1; row <= 5; row++) {

            for(int col = 5; col >= row; col--) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
