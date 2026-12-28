# Sum of Subarray Ranges

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]**, find the sum of the ranges of all possible non-empty subarrays.

The range of a subarray is defined as the difference between its maximum and minimum elements (i.e., maximum - minimum).

 **Note:** The sum of all subarray ranges is guaranteed to fit in a 32-bit signed integer.

 **Examples:** 

```
Input: arr[] = [1, 2, 3]
Output: 4
Explanation: All possible non-empty subarrays and their corresponding ranges are:
[1] -> 1 - 1 = 0
[2] -> 2 - 2 = 0
[3] -> 3 - 3 = 0
[1, 2] -> 2 - 1 = 1
[2, 3] -> 3 - 2 = 1
[1, 2, 3] -> 3 - 1 = 2 Therefore, the sum of all subarray ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
``` ```
Input: arr[] = [-32, 0, -2, 72]
Output: 318
Explanation: All possible non-empty subarrays and their corresponding ranges are:
[-32] -> -32 - (-32) = 0
[0] -> 0 - 0 = 0 [-2] -> -2 - (-2) = 0 [72] -> 72 - 72 = 0 [-32, 0] -> 0 - (-32) = 32 [0, -2] -> 0 - (-2) = 2 [-2, 72] -> 72 - (-2) = 74 [-32, 0, -2] -> 0 - (-32) = 32 [0, -2, 72] -> 72 - (-2) = 74 [-32, 0, -2, 72] -> 72 - (-32) = 104 Therefore, the sum of all subarray ranges is 0 + 0 + 0 + 0 + 32 + 2 + 74 + 32 + 74 + 104 = 318.
```

## Solution

**Language:** Java  
**Runtime:** 0.3 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T12:34:46.245Z  

```java
class Solution {
    public int subarrayRanges(int[] arr) {
        return (int)(solve(arr, true) - solve(arr, false));
    }

    public long solve(int[] arr, boolean max) {
        int n = arr.length;
        int[] st = new int[n];
        int top = -1;
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n ||
                  (max ? arr[st[top]] < arr[i]
                       : arr[st[top]] > arr[i]))) {

                int mid = st[top--];
                int left = top == -1 ? -1 : st[top];

                sum += (long) arr[mid] *
                       (mid - left) * (i - mid);
            }

            if (i < n) {
                st[++top] = i;
            }
        }

        return sum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1)