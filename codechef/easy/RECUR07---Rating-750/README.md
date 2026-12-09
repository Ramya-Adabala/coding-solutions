# RECUR07 - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Print Pattern

You are given an integer $N$, you have to print an upside down triangle with stars of base $N$.

For example: for $N = 5$:

```
  *
  
***
**
*

```

### Input Format
- You are given a single integer in input $N$.
### Output Format

You have to output a the pattern specified above based on the integer $N$.

### Constraints

$1 \leq N \leq 10$

### Sample 1:
Input
Output

```
4
```

```
  
***
**
*
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T06:03:35.343Z  

```java
static void printPattern(int n) {
    //Write your code here
    if (n==0) return;
for(int i=0;i<n;i++){
    System.out.print("*");
}
    System.out.println();
    printPattern(n-1);
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RECUR07)