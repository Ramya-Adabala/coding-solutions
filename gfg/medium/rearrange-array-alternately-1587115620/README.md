# Rearrange Array Alternately

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of non-negative integers. Your task is to rearrange the array elements alternatively i.e. first element should be the max value, the second should be the min value, the third should be the second max, the fourth should be the second min, and so on.

 **Note:** Modify the original array itself. You do not have to return anything.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5, 6]
Output: [6, 1, 5, 2, 4, 3]
Explanation: Max element = 6, min = 1, second max = 5, second min = 2, and so on... The modified array is: [6, 1, 5, 2, 4, 3]
``` ```
Input: arr[]= [10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110]
Output: [110, 10, 100, 20, 90, 30, 80, 40, 70, 50, 60]
Explanation: Max element = 110, min = 10, second max = 100, second min = 20, and so on... Modified array is : [110, 10, 100, 20, 90, 30, 80, 40, 70, 50, 60]

``` ```
Input: arr[]= [1]
Output: [1]
```

## Solution

**Language:** Java  
**Runtime:** 0.33 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T12:07:17.341Z  

```java
class Solution {
    public void rearrange(int nums[]) {
        ArrayList<Integer> max = new ArrayList<>();
        ArrayList<Integer> min = new ArrayList<>();
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;
        int mid = (left + right) / 2;
        int last = nums[mid];
       if(nums.length % 2 == 0){
           for (int i = 0; i <= mid; i++) {
               min.add(nums[i]);
           }
           for (int i = nums.length - 1; i > mid; i--) {
               max.add(nums[i]);
           }
           int j = 0;
           for(int i = 0;i<max.size();i++){
               nums[j++] = max.get(i);
               nums[j++] = min.get(i);
           }
       }
       else{
           for (int i = 0; i < mid; i++) {
               min.add(nums[i]);
           }
           for (int i = nums.length - 1; i > mid; i--) {
               max.add(nums[i]);
           }
           int j = 0;
           for(int i = 0;i<max.size();i++){
               nums[j++] = max.get(i);
               nums[j++] = min.get(i);
           }

           if(nums.length % 2 != 0){
               nums[nums.length - 1] = last;
           }
       }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/-rearrange-array-alternately-1587115620/1)