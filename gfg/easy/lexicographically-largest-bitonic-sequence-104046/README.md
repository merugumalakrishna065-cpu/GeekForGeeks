# Lexicographically Largest Bitonic Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given three integers **n**, **l** and **r**, construct the lexicographically largest bitonic sequence of length **n** such that every element lies within the range [l, r] (inclusive).

- A bitonic sequence is a sequence that first strictly increases and then strictly decreases, with exactly one peak element.
- Both the strictly increasing and strictly decreasing parts must contain at least two elements each, including the common peak element.

If no such sequence can be constructed, return [-1].

 **Examples:** 

```
Input: n = 5, l = 3, r = 10
Output: [9, 10, 9, 8, 7]
Explanation: The sequence strictly increases from 9 to 10 and then strictly decreases from 10 to 7. It is the lexicographically largest valid bitonic sequence of length 5 within the given range.
``` ```
Input: n = 7, l = 2, r = 5
Output: [2, 3, 4, 5, 4, 3, 2]
Explanation: The sequence strictly increases from 2 to 5 and then strictly decreases from 5 to 2.
``` ```
Input: n = 6, l = 1, r = 3
Output: [-1]
Explanation: The maximum possible length of a bitonic sequence is 5. Therefore, constructing a sequence of length 6 is not possible.
```

## Solution

**Language:** Java  
**Runtime:** 1.25 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T10:27:02.412Z  

```java
class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        if (n < 3 || n > 2 * (r - l) + 1) {
            return new int[]{-1};
        }

        int[] arr = new int[n];

        int start = Math.min(r - 1, 2 * r - l - n + 1);

        int i = 0;

        for (int j = start; j <= r; j++) {
            arr[i] = j;
            i++;
        }

        for (int j = r - 1; i < n; j--) {
            arr[i] = j;
            i++;
        }

        return arr;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1)