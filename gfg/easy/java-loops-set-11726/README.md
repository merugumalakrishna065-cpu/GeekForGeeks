# For Loop

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, print the first n positive even numbers in increasing order in a single line using a for loop.

 **Examples:** 

```
Input: n = 2
Output: 2 4
Explanation: The first 2 positive even numbers are 2 and 4.
``` ```
Input: n = 6
Output: 2 4 6 8 10 12 
Explanation: The first 6 positive even numbers are 2, 4, 6, 8, 10 and 12.
```

## Solution

**Language:** Python  
**Runtime:** 0.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T03:32:23.189Z  

```py
if __name__ == "__main__":
    n = int(input())
for i in range(1, n + 1):
    print(i * 2, end=" ")

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-loops-set-11726/1)