# Nth Term of Product Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n** and an array **arr[]** of size **k,** representing the first k terms of a sequence, find the term **F(n)**. Each subsequent term is defined as the product of the previous k terms.

The sequence is defined as follows:

- F(i) = arr[i], for 0 ≤ i < k.
- F(i) = F(i - 1) × F(i - 2) ×... × F(i - k), for i ≥ k.

Here, F(i) represents the term at index i. Since the answer can be very large, return it modulo 109 + 7.

 **Note:** The sequence follows zero-based indexing.

### Examples:
```
Input: n = 5, arr[] = [1, 2]
Output: 32
Explanation: Each term is the product of the previous two terms. The sequence is [1, 2, 2, 4, 8, 32]. Therefore, F5 = 32.
``` ```
Input: n = 5, arr[] = [1, 2, 3]
Output: 648
Explanation: Each term is the product of the previous three terms. The sequence is [1, 2, 3, 6, 36, 648]. Therefore, F5 = 648.
``` ```
Input: n = 7, arr[] = [2, 3]
Output: 408146688
Explanation: The sequence is [2, 3, 6, 18, 108, 1944, 209952, 408146688]. Therefore, F7 = 408146688.
```

## Solution

**Language:** Java  
**Runtime:** 0.34 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T02:46:05.534Z  

```java
class Solution {

    long power(long a, long b) {
        long ans = 1;
        long mod = 1000000007;

        while(b > 0) {
            if(b % 2 == 1)
                ans = ans * a % mod;

            a = a * a % mod;
            b = b / 2;
        }

        return ans;
    }

    public int findNthTerm(int n, int[] arr) {
        long mod = 1000000007;
        int k = arr.length;

        int[] result = new int[n+1];

        long product = 1;
        int zero = 0;

        for(int i = 0; i < k; i++) {
            result[i] = (int)((arr[i] % mod + mod) % mod);

            if(result[i] == 0)
                zero++;
            else
                product = product * result[i] % mod;
        }

        for(int i = k; i <= n; i++) {

            result[i] = zero > 0 ? 0 : (int)product;

            int old = result[i-k];

            if(old == 0)
                zero--;
            else
                product = product * power(old, mod-2) % mod;

            if(result[i] == 0)
                zero++;
            else
                product = product * result[i] % mod;
        }

        return result[n];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1)