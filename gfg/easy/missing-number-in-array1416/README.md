# Missing in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of size n - 1 containing distinct integers in the range [1, n]. The array represents a permutation of the integers from 1 to n with exactly one element missing.

Find and return the missing element.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 5]
Output: 4
Explanation: All the numbers from 1 to 5 are present except 4.

``` ```
Input: arr[] = [8, 2, 4, 5, 3, 7, 1]
Output: 6
Explanation: All the numbers from 1 to 8 are present except 6.
``` ```
Input: arr[] = [1]
Output: 2
Explanation: Only 1 is present so the missing element is 2.

```

## Solution

**Language:** Java  
**Runtime:** 0.32 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T14:41:55.968Z  

```java
class Solution {
    int missingNum(int arr[]) {
    // Arrays.sort(arr);
     int n=arr.length+1;
     //if(arr[0]!=1)
    // return 1;
    // if(arr[0]==1 &&n==1)
     //return 2;
     //for(int i=0;i<n;i++){
      //   if(arr[i]-arr[i-1]==1)
      //   return arr[i]-1;
    // }
        //return 0;
        int ans=0;
        
    for(int i=0;i<arr.length;i++){
        ans=ans^arr[i];
    }
    for(int i=1;i<=n;i++){
        ans=ans^i;
    }
    return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/missing-number-in-array1416/1)