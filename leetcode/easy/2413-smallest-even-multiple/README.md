# Smallest Even Multiple

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a **positive** integer `n`, return *the smallest positive integer that is a multiple of **both*** `2` *and* `n`.

 

Original
Java
 **Example 1:** 

```
Input: n = 5
Output: 10
Explanation: The smallest multiple of both 5 and 2 is 10.

```

 **Example 2:** 

```
Input: n = 6
Output: 6
Explanation: The smallest multiple of both 6 and 2 is 6. Note that a number is a multiple of itself.

```

 

 **Constraints:** 

- `1 <= n <= 150`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.7 MB (beats 25.86%)  
**Submitted:** 2026-12-31T08:25:38.684Z  

```java
class Solution {
     static int gcd(int a , int b){
    
        while(b!=0){
           int rem = a%b;
           a= b;
           b=rem;
            
        }
        return a;
    }
    static int lcm(int x,int y){
        return (x*y)/gcd(x,y);
    }
    public int smallestEvenMultiple(int n) {
       return lcm(2,n);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/smallest-even-multiple/)