# PRIMEFACT06 - Rating 680

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Counting Divisors - I

Given a positive integer $N$, the objective is to return the count of divisors of the number $N$ including the number $1$ and the number $N$ itself.

For example, if $x=18$, the correct answer is $6$ because its divisors are $1, 2, 3, 6, 9,18$.

Note that we want to also count factors which aren't prime.

### Input Format

The first line contains a single integer $T$ denoting the number of testcase

The only line of each test case contains an integer $N$ whose divisor count has to be returned.

### Output Format

For each integer, print the number of its divisors.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 1000$
### Sample 1:
Input
Output

```
3
16
17
18

```

```
5
2
6
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T13:13:15.634Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0)
        {
            int N = sc.nextInt();
            int count = 0;

            for (int i = 1; i <= N; i++)
            {
                if (N % i == 0)
                {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PRIMEFACT06)