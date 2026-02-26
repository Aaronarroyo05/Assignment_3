import java.util.Scanner;

public class Question1 {

    // Recursive function to compute the length of a string S
    public static int recursiveLength(String s) {
        if (s == null || s.equals("")) {
            return 0;
        }
        return 1 + recursiveLength(s.substring(1));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string S: ");
        String s = in.nextLine();

        int len = recursiveLength(s);
        System.out.println("Length of S = " + len);

        /*
         * Runtime: T(n) = T(n-1) + O(1) = O(n)
         */
        in.close();
    }
}
