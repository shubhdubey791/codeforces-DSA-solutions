class Solution {
    public boolean isPower(int x, int y) {
       double div  = Math.log(y)/Math.log(x);
       int num = (int)div;
       if(num==div)
       return true;
       else 
       return false;
       }
}