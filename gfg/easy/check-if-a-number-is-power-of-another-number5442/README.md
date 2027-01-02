# Check for Power

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two positive integers **x** and **y**, determine if y is a power of x. If y is a power of x, return true. Otherwise, return false.

 **Examples:** 

```
Input: x = 2, y = 8
Output: true 
Explanation: 23 is equal to 8.
``` ```
Input: x = 1, y = 8
Output: false
Explanation: Any power of 1 is not equal to 8.
``` ```
Input: x = 46, y = 205962976
Output: true
Explanation: 465 is equal to 205962976.
``` ```
Input: x = 50, y = 312500000
Output: true
Explanation: 505 is equal to 312500000.
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T04:45:57.140Z  

```java
class Solution {
    public boolean isPower(int x, int y) {
       double div  = Math.log(y)/Math.log(x);
       int num = (int)div;
       if(num==div)
       return true;
       else 
       return false;
       }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-a-number-is-power-of-another-number5442/1)