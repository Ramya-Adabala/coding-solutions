# Remove Common and Concat

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings, **s1** and **s2**. Remove all characters that are common in both strings and then combine the remaining characters from each string to form a new string.

- The characters that are not shared between the two strings should appear in the result in the same order as they appear in their respective original strings.
- If no characters are left after removing the common characters, return "-1"

 **Examples:** 

```
Input: s1 = "aacdb", s2 = "gafd"
Output: "cbgf"
Explanation: The common characters of s1 and s2 are: a,d. The uncommon characters of s1 and s2 are c, b, g and f. Thus the modified string with uncommon characters concatenated is cbgf.

``` ```
Input: s1 = "abcs", s2 = "cxzca"
Output: "bsxz"
Explanation: The common characters of s1 and s2 are: a,c. The uncommon characters of s1 and s2 are b,s,x and z. Thus the modified string with uncommon characters concatenated is bsxz.
```

## Solution

**Language:** Java  
**Runtime:** 0.36 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T02:25:36.166Z  

```java
class Solution {
    public static String concatenatedString(String s1, String s2) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s1.toCharArray()){
            if(!s2.contains(ch+"")){
                sb.append(ch);
            }}
        for(char ch:s2.toCharArray()){
            if(!s1.contains(ch+"")){
                sb.append(ch+"");
            }}
        return sb.length()>0? sb.toString():"-1";
    }}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-common-characters-and-concatenate-1587115621/1)