class Solution {
    int sumOfSeries(int n) {
        int sum  = n*(n+1)/2;
        int cube =(int) Math.pow(sum,2);
        return cube;
        
    }
}