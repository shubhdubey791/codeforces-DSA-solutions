# GCD of Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** consisting of positive integers, find the GCD of all the elements in the array.

 **Examples:** 

```
Input: arr = [1, 2, 3]
Output: 1
Explanation: GCD of 1, 2 and 3 is 1.
``` ```
Input: arr = [2, 4, 6, 8]
Output: 2
Explanation: GCD of all the numbers is 2.
```

## Solution

**Language:** Java  
**Runtime:** 0.22 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T04:59:03.650Z  

```java
class Solution {
    public int gcd(int arr[]) {
   int min  = arr[0];
   for(int i = 0;i<arr.length;i++){
       if(arr[i]<min)
       min = arr[i];
       
   }
for(int i = 0;i<arr.length;i++){
    
    if(arr[i]%min != 0)
    
    return 1;
    
}
     return min;    
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/gcd-of-array0614/1)