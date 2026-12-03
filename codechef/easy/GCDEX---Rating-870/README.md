# GCDEX - Rating 870

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### GCD of the Extremes

Chef has an array $A$ of $N$ positive integers. He chooses the  **smallest**  and  **largest**  values in the array.

Find the  **greatest common divisor (GCD)**  of these two values. The GCD is the largest positive integer that divides both values exactly.

### Input Format
- The first line contains an integer $N$, the length of the array.
- The second line contains $N$ space-separated integers $A_1,A_2,\ldots,A_N$.
### Output Format

Print a single integer — the GCD of the smallest and largest values in $A$.

### Constraints
- $1 \le N \le 10^5$
- $1 \le A_i \le 10^9$
### Sample 1:
Input
Output

```
5
2 4 6 8 10
```

```
2
```

### Explanation:

The smallest value is $2$ and the largest is $10$. Their GCD is $2$.

### Sample 2:
Input
Output

```
4
15 25 35 45
```

```
15
```

### Explanation:

The smallest value is $15$ and the largest is $45$. Their GCD is $15$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T15:24:42.336Z  

```java
import java.io.*;
public class Main {
    static final BufferedInputStream in=new BufferedInputStream(System.in);
    static int nextInt() throws IOException {
        int c;do{c=in.read();}while(c!=-1 && c<=32);
        int x=0;while(c>='0' && c<='9'){x=x*10+c-'0';c=in.read();}return x;
    }
    public static void main(String[] args) throws Exception {
        int n=nextInt(),smallest=1000000000,largest=1;
        while(n-->0){int x=nextInt();smallest=Math.min(smallest,x);largest=Math.max(largest,x);}
        while(largest!=0){int r=smallest%largest;smallest=largest;largest=r;}
        System.out.println(smallest);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/GCDEX)