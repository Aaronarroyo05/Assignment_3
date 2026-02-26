import java.util.Scanner;

public class Question4 {

    public static int countDigitRecursive(long n, int d) {
        if (n < 0) n = -n;
        if (n == 0) return (d == 0) ? 1 : 0;
        return helper(n, d);
    }

    private static int helper(long n, int d) {
        if (n == 0) return 0;
        int last = (int)(n % 10);
        int countHere = (last == d) ? 1 : 0;
        return countHere + helper(n / 10, d);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a long integer N: ");
        long N = in.nextLong();

        System.out.print("Enter a digit D (0–9): ");
        int D = in.nextInt();

        int count = countDigitRecursive(N, D);
        System.out.println("Digit " + D + " occurs " + count + " time(s).");

        /*
         * Runtime: O(k) where k = number of digits
         */
        in.close();
    }
}
