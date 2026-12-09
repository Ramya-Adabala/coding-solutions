# RECUR09 - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Linear Search using Recursion

You are given an array $Arr$ and an integer $X$. You have to search the array $Arr$ and check if $X$ exists in $Arr$ or not, if yes print the first position of $X$ else print $-1$.

### Input Format
- The first line contains two integers $N$ and $X$ - denoting the number of elements in $Arr$ and the number to search in the array.
- The second line contains $N$ integers.
### Output Format

Output the first index of $X$ in $Arr$ if it exists, else output $-1$.

### Constraints
- $1 \leq N \leq 10^5$.
- $1 \leq A_i \leq 10^5$.
- $1 \leq X\leq 10^5$.
### Sample 1:
Input
Output

```
5 9
1 4 9 2 8
```

```
2
```

### Sample 2:
Input
Output

```
3 1
2 3 4
```

```
-1
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T06:07:12.296Z  

```java
import java.util.Scanner;

class Codechef {
    static int linearSearch(int[] arr, int n, int x) {
        //Write your code here
        if(n==arr.length){
            return -1;
        }
        if(arr[n]==x) return n;
        return linearSearch(arr,n+1,x);
        
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int x = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println(linearSearch(arr, 0, x));
        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RECUR09)