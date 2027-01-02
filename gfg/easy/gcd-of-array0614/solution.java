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