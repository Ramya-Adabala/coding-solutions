# PRIMEFACT06 - Rating 680

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** default  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T13:13:04.805Z  

```default
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static int distinctPrimeFactors(int n) {
        Set<Integer> primes = new HashSet<>();
        int x = n;
        for (int i = 2; i * i <= x; i++) {
            while (n % i == 0) {
                n /= i;
                primes.add(i);
            }
        }

        if (n > 2) {
            primes.add(n);
        }

        return primes.size();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int num = scanner.nextInt();
            if (num <= 2) {
                System.out.println(1);
                continue;
            }
            System.out.println(distinctPrimeFactors(num));
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/PRIMEFACT06)