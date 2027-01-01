# Strong Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A Strong Number is a number whose value is equal to the sum of the factorials of its digits.

Given a positive integer **n**, find if it is a Strong Number.

 **Examples:** 

```
Input: 145
Output: true
Explanation: The sum of the factorials of its digits is: 1! + 4! + 5! = 1 + 24 + 120 = 145.
Since the sum equals the original number, 145 is a Strong Number.

``` ```
Input: 5314
Output: false
Explanation: The sum of the factorials of its digits is not equal to 5314. Therefore, it is not a Strong Number.
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T16:51:54.409Z  

```java
class Solution {
    static int fact(int x){
        int product = 1;
        for(int i = 1; i<=x;i++){
            product = product*i;
        }
        
        return product;
    }
    public boolean isStrong(int n) {
        int temp  = n;
        int sum = 0;
        while(n!=0){
            
            
            int rem  = n%10;
            sum = sum + fact(rem);
            n= n/10;
        }
        if(temp == sum)
        return true;
        else 
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/strong-numbers4336/1)