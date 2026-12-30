# Binary to Decimal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **b** representing a binary number, return its decimal equivalent as an integer.

 **Examples:** 

```
Input: b = "111"
Output: 7
Explanation: The decimal equivalent of the binary number 111 is 22 + 21 + 20 = 7.
``` ```
Input: b = "1010"
Output: 10
Explanation: The decimal equivalent of the binary number 1010 is 23 + 21 = 10.
``` ```
Input: b = "100001"
Output: 33
Explanation: The decimal equivalent of the binary number 100001 is 25 + 20 = 33.
```

## Solution

**Language:** Python  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T15:03:28.932Z  

```py

class Solution:
    def binaryToDecimal(self, b):
        r = 0
        for n in range(0, len(b)):
            i = 2 ** n * int(b[len(b)-1-n])
            r = r + i
        return r

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/binary-number-to-decimal-number3525/1)