# Evaluate Formulae

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given four inputs that are stored in variables **a, b, c,** and **d.** Write an expression to evaluate the following formula. Use integer division. The expression should be a single statement.

 **Examples:** 

```
Input: a = 10, b = 4, c = 7, d = 9
Output: 11
Explanation: The sum of a and b is 14. Dividing it by c gives 2. Adding d to the result gives the final answer 11.
``` ```
Input: a = 5, b = 6, c = 8, d = 9
Output: 10
Explanation: The sum of a and b is 11. Dividing it by c gives 1. Adding d to the result gives the final answer 10.
```

## Solution

**Language:** Python  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T17:30:27.047Z  

```py
a = int(input())
b = int(input())
c = int(input())
d = int(input())

e = (a + b) // c + d
print(e)
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/evaluate-formulae--133849/1)