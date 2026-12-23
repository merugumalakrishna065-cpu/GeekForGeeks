# Compare Two Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers **a** and **b**, print 1 if a is greater than b; otherwise, print 0.

 **Example :** 

```
Input: a = 4, b = 6
Output: 0
Explanation: Since 4 is smaller than 6, the output is 0.
``` ```
Input: a = 2, b = -9
Output: 1
Explanation: Since 2 is greater than -9, the output is 1.
``` ```
Input: a = 5, b = 5
Output: 0
Explanation: Since both numbers are equal, a is not greater than b.
```

## Solution

**Language:** Python  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T05:36:10.264Z  

```py
a = int(input())
b = int(input())
if(a<=b):
    print("0")
else:
    print("1")
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/compare-two-numbers/1)