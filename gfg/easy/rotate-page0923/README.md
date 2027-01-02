# Rotate Page

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given three points **A(a1, a2)**, **B(b1, b2)**, and **C(c1, c2)** on a page, find if the page can be rotated by some angle in either direction such that the new position of A becomes the old position of B, and the new position of B becomes the old position of C.

 **Examples:** 

```
Input: a1 = 1, a2 = 1, b1 = 1, b2 = 1, c1 = 1, c2 = 0
Output: false
Explanation: The distance between A and B is 0, while the distance between B and C is 1. Hence, no rotation is possible.

``` ```
Input: a1 = 0, a2 = 1, b1 = 1, b2 = 1, c1 = 1, c2 = 0
Output: true
Explanation: The distances AB and BC are equal, so AB can be rotated by 90 degrees to coincide with BC.

```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T06:26:45.371Z  

```java
class Solution {
    static double dist(int x1 ,int y1,int x2,int y2){
        
       double distance =Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
        return distance;
    }
    boolean possibleOrNot(int a1, int a2, int b1, int b2, int c1, int c2) {
        
        if(dist(a1,a2,b1,b2)==dist(b1,b2,c1,c2))
        return true;
        else return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rotate-page0923/1)