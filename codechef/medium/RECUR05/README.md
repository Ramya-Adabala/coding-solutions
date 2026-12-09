# RECUR05

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Fibonacci Series

Given an integer $N$, output the $N^{th}$ term in the Fibonacci Series.
The Fibonacci Series is : `0 1 1 2 3 5 8...`

### Video Explanation
### Input Format
- The only line contains a single integer $N$
### Output Format
- Output the $N^{th}$ term in the Fibonacci Series.
### Constraints
- $1 \leq N \leq 100$
### Sample 1:
Input
Output

```
1
```

```
0
```

### Sample 2:
Input
Output

```
2
```

```
1
```

### Sample 3:
Input
Output

```
7
```

```
8
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T05:58:27.741Z  

```java
import java.util.Scanner;

public class Main {
    static int fib(int n) {
        //Write your code here
        if(n==1) return 0;
        if(n==2) return 1;
        else return fib(n-1)+fib(n-2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(fib(n));
        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RECUR05)