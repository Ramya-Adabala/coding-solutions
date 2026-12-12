# Valid Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A phrase is a  **palindrome**  if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` *if it is a  **palindrome**, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.

```

 **Example 2:** 

```
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.

```

 **Example 3:** 

```
Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.

```

 

 **Constraints:** 

- 1 <= s.length <= 2 * 105
- s consists only of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 119 ms (beats 7.79%)  
**Memory:** 47.5 MB (beats 6.19%)  
**Submitted:** 2026-12-12T02:27:27.997Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        if(s.equals(" ")) return true;
        String t="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetterOrDigit(ch))
            t=t+ch;
        }
        int k=0,l=t.length()-1;
       while(k<l){
        if(t.charAt(k)!=t.charAt(l)){
        return false;}
        k++;l--;
    }
    return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome/)