# MODAR03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T04:30:33.834Z  

```java
import java.util.Scanner;

public class Main {
    public static long modexp(long a, long b, long m) {
        a %= m;
        long res = 1;
        while (b > 0) {
            if (b % 2 == 1) {
                res = (res * a) % m;
            }
            a = (a * a) % m;
            b >>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long t = scanner.nextLong();

        while (t-- > 0) {
            long a = scanner.nextLong();
            long b = scanner.nextLong();
            long m = scanner.nextLong();
            System.out.println(modexp(a, b, m));
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MODAR03)