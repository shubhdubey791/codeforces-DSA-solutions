class Solution {
    public boolean isPerfectSquare(int n) {
      
        double sqrt = Math.sqrt(n);
        int ps = (int)sqrt;
        
        if(ps==sqrt)
        return true;
        else return false;
    }
}