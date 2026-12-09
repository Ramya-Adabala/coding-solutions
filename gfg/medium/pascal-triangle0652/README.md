# Pascal Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a positive integer  **n**, return the  **nth row of  *pascal's triangle***.
Pascal's triangle is a triangular array of the binomial coefficients formed by summing up the elements of previous row.

 **Examples:** 

```
Input: n = 4
Output: [1, 3, 3, 1]
Explanation: 4th row of pascal's triangle is [1, 3, 3, 1].
```

```
Input: n = 5
Output: [1, 4, 6, 4, 1]
Explanation: 5th row of pascal's triangle is [1, 4, 6, 4, 1].

```

```
Input: n = 1
Output: [1]
Explanation: 1st row of pascal's triangle is [1].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T06:11:07.781Z  

```java
class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        // code here
        ArrayList<Integer> al=new ArrayList<>();
        int res=1;
        al.add(1);
        for(int i=1;i<n;i++){
            res=res*(n-i);
            res=res/i;
            al.add(res);
        }
        return al;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pascal-triangle0652/1)