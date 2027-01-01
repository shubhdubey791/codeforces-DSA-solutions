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