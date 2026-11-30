# PRIMFACT05 - Rating 1050

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Prime Distinctness

Given a positive integer $N$, the objective is to determine whether integer $N$ is prime or not. If $N$ is prime or $1$, the function should return $1$. Otherwise, if $N$ is not prime, the task is to calculate and return the count of distinct prime factors of $N$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of a single line of input.
### Output Format

For each test case, output on a new line the number of distinct prime factors of the number or print 1 if the number is 1 or prime.

### Constraints
- $1 \leq T \leq 10000$
- $1 \leq N \leq 10000$
### Sample 1:
Input
Output

```
2
121
26
```

```
1
2
```

### Explanation:
- The only Prime factor of 121 is 11 hence the output is 1.
- The Prime Factors of 26 include 2 and 13 hence the output is 2.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T13:12:24.240Z  

```java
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

[View on CodeChef](https://www.codechef.com/problems/PRIMFACT05)