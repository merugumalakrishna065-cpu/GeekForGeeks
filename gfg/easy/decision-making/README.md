# Decision Making

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers, **n** and **m**, check the relation between them. Print "less" if n < m, "equal" if n == m, and "greater" if n > m. Print the result followed by a newline.

 **Examples :** 

```
Input: n = 4, m = 8
Output: less
Explanation: 4 < 8 so print 'less'.
``` ```
Input: n = 8, m = 8
Output: equal
Explanation: 8 = 8 so print 'equal'.
``` ```
Input: n = 8, m = 4
Output: greater
Explanation: 8 > 4 so print 'greater'.
```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T03:27:30.958Z  

```py
n = int(input())
m = int(input())

# code here
if(n<m):
    print("less");
elif(n==m):
    print("equal");
else:
    print("greater")
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/decision-making/1)