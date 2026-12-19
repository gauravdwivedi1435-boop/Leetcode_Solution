class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        String str="";
        for(int i=0;i<n;i++){
            str=str+words[i];
            if(!s.startsWith(str)) return false;
            if(s.equals(str)) return  true;
        }
        return false;
        
    }
}