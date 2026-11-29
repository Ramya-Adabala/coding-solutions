# CANDYDIST - Rating 660

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T02:11:28.856Z  

```py
# cook your dish here
t = int(input())
for _ in range(t):
    sx, sy, ex, ey = map(int, input().split())
    # If they are in the same row or same column, it takes 2 moves
    if sx == ex or sy == ey:
        print(2)
    else:
        print(1)
```

---

[View on CodeChef](https://www.codechef.com/problems/CANDYDIST)