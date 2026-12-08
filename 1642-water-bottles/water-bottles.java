class Solution {
    public int numWaterBottles(int bot, int ex) {
       int max=bot;
       int blank=bot;
       while(blank>=ex){
          int new1=blank/ex;
          max+=new1;
          blank=new1+(blank%ex);

       }
       return max;
        
    }
}