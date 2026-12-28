class Solution {
    public int findClosest(int x, int y, int z) {
        int x1=Math.abs(z-x);
        int y1=Math.abs(z-y);
        if(x1==y1) return 0;
        else if(x1>y1) return 2;
        else return 1;
        
    }
}