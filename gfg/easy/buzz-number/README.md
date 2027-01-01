# Buzz Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A number **n** is said to be a Buzz Number if it ends with 7 OR is divisible by 7.  The task is to check whether the given number is Buzz number or not. 

 **Examples:** 

```
Input: n = 63
Output: true
Explanation: 63 is divisible by 7, one of the condition is satisfied.
``` ```
Input: n = 72
Output: false
Explanation: 72 % 7 != 0, 72 is neither divisible by 7 nor it ends with 7 so it is not a Buzz Number.
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T16:42:32.879Z  

```java
class Solution {
    public boolean isBuzz(int n) {
      int rem = n % 10;
      int div = n % 7;
      if(rem == 7 || div == 0)
      return true;
      else 
      return false;
      
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/buzz-number/1)