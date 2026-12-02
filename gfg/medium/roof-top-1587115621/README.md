# roof-top-1587115621

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T13:55:30.027Z  

```java
class Solution {
    public int maxStep(int[] arr) {
        // code here
        int maxi=0;
        int cur=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i+1]>arr[i]){
                cur++;
                maxi=Math.max(cur,maxi);
            }
            else{
                cur=0;
            }
        }
        return maxi;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/roof-top-1587115621/1)