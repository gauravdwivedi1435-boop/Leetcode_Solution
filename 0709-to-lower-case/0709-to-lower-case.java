class Solution {
    public String toLowerCase(String s) {
        int n=s.length();
        char[] arr=new char[n];
        for(int i=0;i<n;i++){
            int val=(int)s.charAt(i);
            if(val<=90 && val>=65){
                val=val+32;
                char add=(char)val;
                arr[i]=add;
            }
            else{
                arr[i]=s.charAt(i);
            }
        }
        return String.valueOf(arr);
    }
}