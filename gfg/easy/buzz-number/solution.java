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