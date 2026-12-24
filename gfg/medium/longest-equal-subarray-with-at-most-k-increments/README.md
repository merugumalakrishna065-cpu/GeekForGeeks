# Longest Equal Subarray with K Increments

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of positive integers and an integer **k**, find the maximum length of a contiguous subarray whose elements can be made equal using **at most k** increments.

- In one operation, you can increment any element of the array by 1.
- An element can be incremented multiple times, but the total number of operations must not exceed k.

 **Note:** You can only increase the elements, not decrease them.

 **Examples:** 

```
Input: arr[] = [2, 4, 8, 5, 9, 6], k = 6
Output: 3
Explanation: The subarray [8, 5, 9] can be converted into [9, 9, 9] using 5 increments. Hence, the maximum possible length is 3.
``` ```
Input: arr[] = [2, 2, 4], k = 10
Output: 3
Explanation: The entire array can be converted into [4, 4, 4] using 4 increments.
``` ```
Input: arr[] = [1, 2, 3, 4], k = 2
Output: 2
Explanation: The subarray [1, 2] can be converted into [2, 2] using 1 increment. No subarray of length 3 can be made equal within 2 increments.
```

## Solution

**Language:** Java  
**Runtime:** 0.4 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T11:57:10.723Z  

```java
class Solution {
    public int longestEqualK(int[] arr, int k) {
        int maxLength = 1;
        for (int i = 0; i < arr.length; i++) {
            int max = arr[i];
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                max = Math.max(max, arr[j]);
                sum = sum + arr[j];
                int length = j - i + 1;
                long operations = (long) max * length - sum;
                if (operations <= k) {
                    maxLength = Math.max(maxLength, length);
                } else {
                    break;
                }
            }
        }
        return maxLength;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1)