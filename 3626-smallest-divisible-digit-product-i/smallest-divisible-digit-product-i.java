class Solution {
    public int smallestNumber(int n, int t) {
        int temp=n;
        while(temp<=100){
            int product=1;
            int x=temp;
            while(x>0){
                int dig=x%10;
                product=product*dig;
                x=x/10;
            }
            if(product%t==0){
                return temp;
            }
            else{
                temp++;
            }

        }
        return -1;
        
    }
}