# Vowel or Not

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a character **ch** representing an English alphabet, determine whether it is a vowel or not.

Print "true" if the character is a vowel, otherwise print "false".

 **Examples:** 

```
Input: ch = 'a'
Output: true
Explanation: 'a' is a vowel.
``` ```
Input: ch = 'Z'
Output: false
Explanation: 'Z' is not a vowel.
```

## Solution

**Language:** Python  
**Runtime:** 0.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T03:20:04.513Z  

```py
ch = input().strip()[0]
if(ch=='a'or ch=='A' or ch=='e' or ch=='E'or ch=='i'or ch=='I'or ch=='o'or ch=='O'or ch=='u'or ch=='U'):
    print("true")
else:
    print("false")

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/vowel-or-not0831/1)