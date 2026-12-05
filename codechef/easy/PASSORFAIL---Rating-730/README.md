# PASSORFAIL - Rating 730

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T16:33:55.203Z  

```py
for _ in range(int(input())):
    a, b, x, y = map(int, input().split())
    
    # Compare time taken: A/X vs B/Y using cross-multiplication (A*Y vs B*X)
    if a * y == b * x:
        print('Both')
    elif a * y < b * x:
        print('Chef')
    else:
        print('Chefina')
```

---

[View on CodeChef](https://www.codechef.com/problems/PASSORFAIL)