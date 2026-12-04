import java.util.Scanner;

public class Main {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] A = new int[n];

            for (int i = 0; i < n; i++) {
                A[i] = scanner.nextInt();
            }

            int g = A[0];
            for (int i = 1; i < n; i++) {
                g = gcd(g, A[i]);
            }

            for (int i = 0; i < n; i++) {
                System.out.print(A[i] / g + " ");
            }
            System.out.println();
        }
    }
}
