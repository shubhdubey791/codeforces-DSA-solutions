# Check Perfect Square

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer **n**, return true if it is a perfect square, otherwise return false. A number is called a **perfect square** if it can be written in the form a × a, where a is an integer.

 **Examples:** 

```
Input: n = 35
Output: false 
Explanation: 35 is not a perfect square.
``` ```
Input: n = 49
Output: true
Explanation: 49 is a perfect square (7 * 7 = 49).
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T14:52:35.115Z  

```java
class Solution {
    public boolean isPerfectSquare(int n) {
      
        double sqrt = Math.sqrt(n);
        int ps = (int)sqrt;
        
        if(ps==sqrt)
        return true;
        else return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-perfect-square5253/1)