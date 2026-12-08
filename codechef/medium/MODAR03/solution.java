import java.util.Scanner;

public class Main {
    static final int MOD = 1000000007;

    public static long computeSumOfSquares(int[] arr) {
        long sum = 0;
        for (int num : arr) {
            sum = (sum + (num * (long) num) % MOD) % MOD;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int[] arr = new int[n];
            for (int j = 0; j < n; j++) {
                arr[j] = scanner.nextInt() % MOD;
            }

            long result = computeSumOfSquares(arr);
            System.out.println(result);
        }
    }
}
