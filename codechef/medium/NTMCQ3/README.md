# NTMCQ3

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multiple Choice Question

For most integers $n$, we can pair up all their factors such that their product is $n$.
Note we are talking about all factors, not just prime factors.

For example, the factors of $18$ are $\{1, 2, 3, 6, 9, 18\}$. These can be paired up as $\{(1, 18), (2, 9), (3, 6)\}$.

For which of these integers can we pair them up like this?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T13:13:00.167Z  

```cpp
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

[View on CodeChef](https://www.codechef.com/problems/NTMCQ3)