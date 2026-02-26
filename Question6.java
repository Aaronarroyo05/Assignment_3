import java.util.Scanner;

public class Question6 {

    public static int sumEvenRecursive(int[] A, int i) {
        if (i == A.length) return 0;
        int add = (A[i] % 2 == 0) ? A[i] : 0;
        return add + sumEvenRecursive(A, i + 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of integers: ");
        int n = in.nextInt();
        int[] A = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            A[i] = in.nextInt();
        }

        System.out.println("Sum of even numbers = " + sumEvenRecursive(A, 0));

        /*
         * Runtime: O(n)
         */
        in.close();
    }
}
