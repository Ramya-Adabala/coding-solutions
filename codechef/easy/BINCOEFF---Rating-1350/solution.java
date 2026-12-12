import java.util.Scanner;

public class Main {
    static final long MOD = 1000000007;
    static final long MAXN = 1000000;

    public static long exp(long x, long n, long m) {
        x %= m;
        long res = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                res = (res * x) % m;
            }
            x = (x * x) % m;
            n /= 2;
        }
        return res;
    }

    public static long[] factorial(long m) {
        long[] fac = new long[(int) MAXN + 1];
        fac[0] = 1;
        for (int i = 1; i <= MAXN; i++) {
            fac[i] = (fac[i - 1] * i) % m;
        }
        return fac;
    }

    public static long[] inverses(long m, long[] fac) {
        long[] inv = new long[(int) MAXN + 1];
        inv[(int) MAXN] = exp(fac[(int) MAXN], m - 2, m);
        for (int i = (int) MAXN; i >= 1; i--) {
            inv[i - 1] = (inv[i] * i) % m;
        }
        return inv;
    }

    public static long choose1(long n, long k, long m, long[] fac, long[] inv) {
        return ((fac[(int) n] * inv[(int) k] % m) * inv[(int) (n - k)]) % m;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        long[] fac = factorial(MOD);
        long[] inv = inverses(MOD, fac);

        while (t-- > 0) {
            long a = scanner.nextLong();
            long b = scanner.nextLong();
            long result = choose1(a, b, MOD, fac, inv);
            System.out.println(result);
        }
    }
}
