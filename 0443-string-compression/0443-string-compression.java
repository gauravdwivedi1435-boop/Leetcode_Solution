class Solution {
    public int compress(char[] original) {
        int n = original.length;
        char[] chars = Arrays.copyOf(original, n);
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n) {
            int freq = 0;
            while (j < n && chars[i] == chars[j]) {
                freq++;
                j++;
            }

            original[k++] = chars[i];

            if (freq > 1) {
                for (char c : String.valueOf(freq).toCharArray()) {
                    original[k++] = c;
                }
            }

            i = j;
        }
        return k;
    }
}






































// class Solution {
//     public int compress(char[] original) {
//         int n=original.length;
//         char[] chars = Arrays.copyOf(original, original.length);
//         int count=0;
//         int i=0;
//         int j=0;
//         int k=0;
//         while(i<n){
//             int freq=0;
//             while(j<n && chars[i]==chars[j] ){
//                 freq++;
//                 j++;
   
//             }
//             if(freq<2){
//                 count++;
//                 original[k]=chars[i];
//                 k++;
//             }
//             else if(freq<10 && freq>1){
//                 count+=2;
//                 original[k]=chars[i];
//                 k++;
//                 original[k]=(String)count;
//                 k++;
                

//             }
//             else if(freq<100 && freq>9){
//                 count+=3;
//                 original[k]=chars[i];
//                 k++;
//                 original[k]=(String)count;
//                 k++;
//             }
//             else if(freq<1000 && freq>99){
//                 count+=4;
//                 original[k]=chars[i];
//                 k++;
//                 original[k]=(char)count;
//                 k++;
//             }
//             else{
//                 count+=5;
//                 original[k]=chars[i];
//                 k++;
//                 original[k]=(char)count;
//                 k++;
//             }
//             i=j;
//         }
//         return count;
//     }
// }