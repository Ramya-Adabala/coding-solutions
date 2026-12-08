# MODAR03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Modular Pitfalls

You are given an array $arr$ consisting of $N$ integers. Your task is to compute the sum of the squares of the elements in the array, and then return the result modulo $10^9+7$.

### Input Format

The first line contains one integer $T$ ($1≤T≤1000$) — the number of test cases.

The second line of each test case contains one integer n ($1≤N≤10^4$) — the length of the array $arr$.

The third line of each test case contains $N$ integers $arr_1,arr_2,…,arr_n$ ($1≤|arr_i|≤10^{18}$) — array $arr$.

### Output Format

For each test case, output on a new line the sum of square of elements of the array, modulo $10^9 + 7$.

### Sample 1:
Input
Output

```
2
5
2 34 4 56 76
3
23 7 21
```

```
10088
1019
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T06:11:12.383Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/MODAR03)