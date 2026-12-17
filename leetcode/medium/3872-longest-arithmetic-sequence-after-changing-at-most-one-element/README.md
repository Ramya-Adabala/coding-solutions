# Longest Arithmetic Sequence After Changing At Most One Element

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

A subarray is **arithmetic** if the difference between consecutive elements in the subarray is constant.

You can replace **at most one** element in `nums` with any **integer**. Then, you select an arithmetic subarray from `nums`.

Return an integer denoting the **maximum** length of the arithmetic subarray you can select.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [9,7,5,10,1]

 **Output:** 5

 **Explanation:** 

- Replace `nums[3] = 10` with 3. The array becomes `[9, 7, 5, 3, 1]`.
- Select the subarray `[ **9, 7, 5, 3, 1** ]`, which is arithmetic because consecutive elements have a common difference of -2.

 **Example 2:** 

 **Input:** nums = [1,2,6,7]

 **Output:** 3

 **Explanation:** 

- Replace `nums[0] = 1` with -2. The array becomes `[-2, 2, 6, 7]`.
- Select the subarray `[ **-2, 2, 6**, 7]`, which is arithmetic because consecutive elements have a common difference of 4.

 

 **Constraints:** 

- `4 <= nums.length <= 105`
- `1 <= nums[i] <= 105`

## Solution

**Language:** Java  
**Runtime:** 26 ms (beats 86.00%)  
**Memory:** 161.4 MB (beats 80.00%)  
**Submitted:** 2026-12-17T12:05:43.898Z  

```java
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = 2; i < n; i++) {
            left[i] = nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]
                    ? left[i - 1] + 1 : 2;
        }
        for (int i = n - 3; i >= 0; i--) {
            right[i] = nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]
                    ? right[i + 1] + 1 : 2;
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);
            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);
            if (i == 0 || i == n - 1) continue;

            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0) continue;

            int d = gap / 2;
            int len = 3;
            if (i > 1 && nums[i - 1] - nums[i - 2] == d) len += left[i - 1] - 1;
            if (i < n - 2 && nums[i + 2] - nums[i + 1] == d) len += right[i + 1] - 1;
            ans = Math.max(ans, len);
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)