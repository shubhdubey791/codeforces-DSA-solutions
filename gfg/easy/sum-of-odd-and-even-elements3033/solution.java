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