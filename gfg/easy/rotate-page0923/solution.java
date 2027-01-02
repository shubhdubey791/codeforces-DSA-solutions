class Solution {
    static double dist(int x1 ,int y1,int x2,int y2){
        
       double distance =Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
        return distance;
    }
    boolean possibleOrNot(int a1, int a2, int b1, int b2, int c1, int c2) {
        
        if(dist(a1,a2,b1,b2)==dist(b1,b2,c1,c2))
        return true;
        else return false;
    }
}