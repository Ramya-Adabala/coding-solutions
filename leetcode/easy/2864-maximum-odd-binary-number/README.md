# Maximum Odd Binary Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a  **binary**  string `s` that contains at least one `'1'`.

You have to  **rearrange**  the bits in such a way that the resulting binary number is the  **maximum odd binary number**  that can be created from this combination.

Return  *a string representing the maximum odd binary number that can be created from the given combination.* 

 **Note** that the resulting string  **can**  have leading zeros.

 

Original
Java
 **Example 1:** 

```
Input: s = "010"
Output: "001"
Explanation: Because there is just one '1', it must be in the last position. So the answer is "001".

```

 **Example 2:** 

```
Input: s = "0101"
Output: "1001"
Explanation: One of the '1's must be in the last position. The maximum number that can be made with the remaining digits is "100". So the answer is "1001".

```

 

 **Constraints:** 

- 1 <= s.length <= 100
- s consists only of '0' and '1'.
- s contains at least one '1'.

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 42.3 MB  
**Submitted:** 2026-12-08T09:16:58.846Z  

```java
import java.util.Arrays;

class Solution {
    public String maximumOddBinaryNumber(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        for (int i = chars.length - 1; i >= 0; i--) {
            if (chars[i] == '1') {
                char temp = chars[i];
                chars[i] = chars[chars.length - 1];
                chars[chars.length - 1] = temp;
                break;
            }
        }
        return new String(chars);
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/maximum-odd-binary-number/)