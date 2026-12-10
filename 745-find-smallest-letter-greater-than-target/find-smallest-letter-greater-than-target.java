class Solution {
    public char nextGreatestLetter(char[] lett, char target) {
        char ans=lett[0];
    
        for(int i=0;i<lett.length;i++){
            int x=(int)lett[i];
            if(x>(int)target){
                ans=(char) x;
                break;
            }
        }
        return ans;
    }
}