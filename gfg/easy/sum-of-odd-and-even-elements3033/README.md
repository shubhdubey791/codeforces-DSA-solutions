# Sum of Odd and Even

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, Return an array containing the sum of **odd** numbers and **even** numbers from 1 to n, where the first number is the sum of odd numbers and the second number is the sum of even numbers.

 **Examples:** 

```
Input: n = 5
Output: 9 6
Explanation: Odd numbers upto 5 are 1, 3, 5 and their sum = 1 + 3 + 5 = 9.Even numbers upto 5 are 2 and 4 and their sum = 2 + 4 = 6.

``` ```
Input: n = 6
Output: 9 12
Explanation: Odd numbers upto 6 are 1, 3, 5 and their sum = 1 + 3 + 5 = 9.Even numbers upto 5 are 2, 4 and 6 and their sum = 2 + 4 + 6 = 12.

```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T05:39:44.727Z  

```java
class Solution {
    public int[] findSum(int n) {
   int[] ans = new int[2];
   if(n%2!=0)
  {
  int ne = n/2;
  int no = n/2 + 1;
  int evensum = ne*(ne+1);
  int oddsum = no*no;
  ans[0]= oddsum;
  ans[1]= evensum;
 
  
  }
  if(n%2==0){
      
     int ne = n/2;
  int no = n/2 ;
  int evensum = ne*(ne+1);
  int oddsum = no*no;
  ans[0]= oddsum;
  ans[1]= evensum;
   
      
      
  }
  return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-odd-and-even-elements3033/1)