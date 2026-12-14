// class Solution {
//     public String replaceDigits(String s) {
//         String ans="";
//         for(int i=0;i<s.length();i++){
//             int n=(int)s.charAt(i);
//             if(n<=57 && n>=48){
//                 int add;
//                 if(i>0){
//                 add=(int) s.charAt(i-1);
//                 }
//                 char ch = (char) (add + (n - 48));
//                 ans=ans+ch;
//             }
//             else{
//                 ans=ans+s.charAt(i);
//             }
//         }
//         return ans;
//     }
// }

class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for (int i = 0; i < s.length(); i++) {
            int n = (int) s.charAt(i);
            if (n <= 57 && n >= 48) {
                int add = 0;
                if (i > 0) {
                    add = (int) s.charAt(i - 1);
                }
                char ch = (char) (add + (n - 48));
                ans = ans + ch;
            } else {
                ans = ans + s.charAt(i);
            }
        }
        return ans;
    }
}
