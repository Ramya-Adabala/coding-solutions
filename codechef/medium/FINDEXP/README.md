# FINDEXP

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Find Exponent

Given three integers $a$, $b$, and $m$, find $a^b \mod m$.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- The only line of each test case consists of three integers - $a, b, m$.
### Output Format

For each test case, output on a new line the answer.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq a,b,m \leq 10^6$
### Sample 1:
Input
Output

```
3
2 4 100
2 4 6
3 2 2

```

```
16
4
1

```

### Explanation:

 **Test case 1:**  $2^4$ = 16, and 16 mod 100 = 16.

 **Test case 2:**  $2^4$ = 16, and 16 mod 10 = 6.

 **Test case 3:**  $3^2$ = 9, and 9 mod 2 = 1.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T06:07:50.847Z  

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

[View on CodeChef](https://www.codechef.com/problems/FINDEXP)