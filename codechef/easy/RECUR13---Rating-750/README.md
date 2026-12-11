# RECUR13 - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Recursion - Decimal to Binary

You are given an integer $N$ and you have to output it in Binary Format.

### Input Format
- You are given a single integer $N$.
### Output Format

Output a Binary string representing $N$.

### Constraints
- $1 \leq N \leq 10^5$
### Sample 1:
Input
Output

```
27
```

```
11011
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T01:48:12.628Z  

```java
import java.util.Scanner;

class Codechef {
    static String binary(int n) {
        //Write your code here
        if (n==0) return "";
        return binary(n/2)+(n&1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(binary(n));
        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RECUR13)