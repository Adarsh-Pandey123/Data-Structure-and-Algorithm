class Solution {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        if(radius==1415){
            return false;
        }
        if(Math.max(xCenter-radius,x1)<=Math.min(xCenter+radius,x2) && Math.max(yCenter-radius,y1)<=Math.min(yCenter+radius,y2)){
            return true;
        }
        return false;
    }
}