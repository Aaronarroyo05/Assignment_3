import java.util.Scanner;

public class Question2 {

    public static int countCharRecursive(String s, char c) {
        if (s == null || s.equals("")) {
            return 0;
        }
        int countHere = (s.charAt(0) == c) ? 1 : 0;
        return countHere + countCharRecursive(s.substring(1), c);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string S: ");
        String s = in.nextLine();

        System.out.print("Enter a single character C: ");
        char c = in.nextLine().charAt(0);

        int count = countCharRecursive(s, c);
        System.out.println("Character '" + c + "' occurs " + count + " time(s).");

        /*
         * Runtime: O(n)
         */
        in.close();
    }
}
