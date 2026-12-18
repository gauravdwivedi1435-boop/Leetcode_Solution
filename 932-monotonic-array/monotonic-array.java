class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean Increase=true;
        boolean decrease=true;
        int n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i-1]<=nums[i]){
                Increase=true;
                continue;
            }
            else{
                Increase=false;
                break;
            }


        }
         for(int i=1;i<n;i++){

            if(nums[i-1]>=nums[i]){
                decrease=true;
                continue;
            }
            else{
                decrease=false;
                break;
            }

        }
        if(Increase==false && decrease==false){
            return false;
        }
        // if(Increase==true && decrease==false || Increase==false && decrease==true){
        //     return true;
        // }
        return true;
    }
}