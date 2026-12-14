class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        char[] ch=new char[n];
        int c=0;//pointer for character array
        for(int i=0;i<n;i++){
            int x=(int)s.charAt(i);
            if(x>=48 && x<=57){
                int add=0;
                if(i>0){
                    add=(int)s.charAt(i);
                    add=(int)s.charAt(i-1)+(add-48);
                    char add2=(char)add;
                    ch[c]=add2;
                    c++;


                }
            }
            else{
                char add1=s.charAt(i);
                ch[c]=add1;
                c++;
            }
        }
        String str=new String(ch);
        return str;
        
    }
}