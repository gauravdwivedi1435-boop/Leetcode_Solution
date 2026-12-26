class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> arr=new HashMap<>();
        List<Integer> ans=new ArrayList<>();
        for(int ele:bulbs){
            if(arr.containsKey(ele)){
                int freq=arr.get(ele);
                arr.put(ele,freq+1);
            }
            else{
                arr.put(ele,1);
            }
        }
        for(int ele:arr.keySet()){
            int freq=arr.get(ele);
            if(freq%2!=0){
                ans.add(ele);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}