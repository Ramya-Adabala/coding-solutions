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
**Submitted:** 2026-12-09T06:08:58.312Z  

```java
import java.util.Scanner;

class Codechef {
    static String checkPalindrome(String s, int n) {
        //Write your code here
        int i=0,j=n-1;
        while(i<=j){
        if(s.charAt(i)==s.charAt(j)){
            i++;j--;
        }
        else return "NO";}
    return "Yes";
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