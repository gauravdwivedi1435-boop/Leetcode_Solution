class Solution {
    public int[] sortArray(int[] nums) {
        // int[] ans=new int[nums.length];
        mergeSort(nums);
        return nums;

    }
    public static void mergeSort(int[] arr){
        int n=arr.length;
        if(n==1) return;
        //create two empty arr
        int [] a=new int[n/2];
        int []b=new int [n-n/2];
        //copy element
        int idx=0; //for the traverse in undivided array
        for(int i=0;i<a.length;i++) a[i]=arr[idx++];
        for(int i=0;i<b.length;i++) b[i]=arr[idx++];
        //recusive call arrays to make it sub problem
        mergeSort(a);
        mergeSort(b);

        //now merge sorted arr
        merge(a,b,arr);

    }
    public static void merge(int[] a,int[] b,int[] c){
        int i=0,j=0,k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]) c[k++]=a[i++];
            else c[k++]=b[j++];
        }
        while(i<a.length) c[k++]=a[i++];
        while(j<b.length) c[k++]=b[j++];
    }
}