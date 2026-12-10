# RECUR11 - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Check Palindrome

You are given a string and you have to tell if it is a Palindrome or not.

 **Note** : A Palindrome is a string that is same when reversed. For example: 'BOB', 'TENET' are Palindromes, while 'TENT' is not a Palindrome

### Input Format
- The first line contains a single string $S$.
### Output Format

You have to output "Yes" if the string is a Palindrome. Otherwise output "No"

### Constraints
- $1 \leq$Length of the String$\leq 10^5$
### Sample 1:
Input
Output

```
tenet
```

```
Yes
```

### Sample 2:
Input
Output

```
rabbit
```

```
No
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T05:24:03.754Z  

```java
import java.util.Scanner;

class Codechef {
    static String checkPalindrome(String s, int n) {
        if (n > s.length() / 2) {
            return "Yes";
        }
        if (s.charAt(n) != s.charAt(s.length() - n - 1)) {
            return "No";
        }
        return checkPalindrome(s, n + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        System.out.println(checkPalindrome(s, 0));
        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RECUR11)