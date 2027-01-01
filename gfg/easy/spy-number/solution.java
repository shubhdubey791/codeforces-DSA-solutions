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
