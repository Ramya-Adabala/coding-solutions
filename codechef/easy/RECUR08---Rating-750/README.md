# RECUR08 - Rating 750

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Linear Search using Recursion

You are given an array $Arr$ and an integer $X$. You have to search the array $Arr$ and check if $X$ exists in $Arr$ or not, if yes print the first position of $X$ else print $-1$.

If we call the `linear_search()` function with index 0 to iterate through the array from the beginning to the end, what will be the base cases in this implementation.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T06:04:39.989Z  

```cpp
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

[View on CodeChef](https://www.codechef.com/problems/RECUR08)