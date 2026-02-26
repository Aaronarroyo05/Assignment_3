import java.util.Scanner;

public class Question3 {

    public static int maxRecursive(int[] A, int i) {
        if (i == A.length - 1) {
            return A[i];
        }
        int maxRest = maxRecursive(A, i + 1);
        return (A[i] > maxRest) ? A[i] : maxRest;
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

        int max = maxRecursive(A, 0);
        System.out.println("Maximum value = " + max);

        /*
         * Runtime: O(n)
         */
        in.close();
    }
}
