# BINCOEFF - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Find Binomial Coefficients

Given two integers $n$, and $k$, find $\binom{n}{k} = \frac{n!}{k!(n-k)!}$. Output the answer modulo $10^9 + 7$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- The only line of each test case consists of two integers - $n, k$.
### Output Format

For each test case, output on a new line the answer.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq k \leq n \leq 10^6$
### Sample 1:
Input
Output

```
3
5 2
5 3
6 4

```

```
10
10
15

```

### Explanation:

 **Test case 1:**  $\frac{n!}{k!(n-k)!} = \frac{5!}{2! *3!} = \frac{5* 4}{2} = 10$

 **Test case 2:**  $\frac{n!}{k!(n-k)!} = \frac{5!}{3!  *2!} = \frac{5* 4}{2} = 10$

 **Test case 3:**  $\frac{n!}{k!(n-k)!} = \frac{6!}{4!  *2!} = \frac{6* 5}{2} = 15$

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T02:21:31.044Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/BINCOEFF)