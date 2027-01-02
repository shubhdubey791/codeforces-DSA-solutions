# Cube Root

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, find the floor of cube root of n.

 **Examples:** 

```
Input: n = 3
Output: 1
Explanation: Cube root of 3 is 1.442 = 1
``` ```
Input: n = 8
Output: 2
Explanation: Cube root of 8 is 2
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T14:47:44.144Z  

```java
class Solution {
    public int cubeRoot(int n) {
        return (int)Math.floor(Math.cbrt(n));
        
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/cube-root-of-a-number0915/1)