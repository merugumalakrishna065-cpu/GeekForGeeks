# Even Odd Game

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n** representing the number of apples in a bag. You and your friend are picking one apple alternately from the bag. The first attempt is always made by you. The person picking the last apple is declared the winner.

Return "You" if you win the game, otherwise return "Friend".

 **Examples:** 

```
Input: n = 9
Output: You
Explanation: Since 9 is odd, you pick the 1st, 3rd, 5th, 7th, and 9th (last) apple.
``` ```
Input: n = 4
Output: Friend
Explanation: Since 4 is even, your friend picks the 2nd and 4th (last) apple.
```

## Solution

**Language:** Python  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T03:35:49.240Z  

```py
n = int(input())
if(n%2==0):
    print("Friend");
else:
    print("You")
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/even-odd-game--153136/1)