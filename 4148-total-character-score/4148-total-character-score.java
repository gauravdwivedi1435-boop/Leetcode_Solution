class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] ans=new int[26];
        for(int i=0;i<chars.length();i++){
            ans[chars.charAt(i)-'a']=limits[i];
        }
        int[] freq=new int[26];
        for(int i=0;i<word.length();i++){
            freq[word.charAt(i)-'a']++;
        }
        int score=0;
        for(int i=0;i<26;i++){
            score+=Math.min(freq[i],ans[i]);
        }
        return score;
    }
}