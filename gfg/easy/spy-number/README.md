# Spy Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Your are given a number **n** . The number is said to be a Spy number if the sum of all the digits is equal to the product of all digits. Return true if number is Spy number, else false.

 **Examples:** 

```
Input: n = 1412
Output: true
Explanation: 
sum = (1 + 4 + 1 + 2) = 8
product = (1 *4* 1 * 2) = 8
since, sum == product, 1412 is Spy number
``` ```
Input: n = 13
Output: false
Explanation: 
sum = (1 + 3) = 4
product = (1 * 3) = 3
since, sum != product, 13 is not a Spy number  
```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T16:34:44.474Z  

```java
class Solution {
    public boolean checkSpy(int n) {
        int sum = 0;
        int product  = 1;
        while(n!=0){
            int rem = n%10;
            sum = sum +rem;
            product  = product*rem;
            n= n/10;
            
            
        }
        if(sum == product)
        return true;
        else 
        return false;
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/spy-number/1)