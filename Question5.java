import java.util.Scanner;

public class Question5 {

    public static String reverseRecursive(String s) {
        StringBuilder sb = new StringBuilder();
        reverseHelper(s, s.length() - 1, sb);
        return sb.toString();
    }

    private static void reverseHelper(String s, int index, StringBuilder sb) {
        if (index < 0) return;
        sb.append(s.charAt(index));
        reverseHelper(s, index - 1, sb);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string S: ");
        String s = in.nextLine();

        System.out.println("Reversed: " + reverseRecursive(s));

        /*
         * Runtime: O(n)
         */
        in.close();
    }
}
