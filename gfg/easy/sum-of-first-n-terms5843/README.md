# Sum of Natural Number Cubes

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n,** calculate the sum of series **13 + 23 + 33 + 43 + …** till n-th term.

 **Examples:** 

```
Input: n = 5
Output: 225
Explanation: 13 + 23 + 33 + 43 + 53 = 225
``` ```
Input: n = 7
Output: 784
Explanation: 13 + 23 + 33 + 43 + 53 + 63 + 73 = 784
```

## Solution

**Language:** Java  
**Runtime:** 0.06 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T05:01:58.729Z  

```java
class Solution {
    int sumOfSeries(int n) {
        int sum  = n*(n+1)/2;
        int cube =(int) Math.pow(sum,2);
        return cube;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-first-n-terms5843/1)