class Solution {
    public int minimumBuckets(String s) {
        int n=s.length();
        int feed=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='H'){
                if(i+1<n && s.charAt(i+1)=='.'){
                    feed++;
                    i+=2;
                }
                else if(i-1>=0 && s.charAt(i-1)=='.'){
                    feed++;
                }
                else{
                    return -1;
                }
            }
        }
        return feed;
        
    }
}