class Solution {
    public int subarraySum(int[] nums, int k) {
        int c=0;
        HashMap <Integer,Integer> tag= new HashMap<>();
        tag.put(0,1);
        int sum=0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];

             if(tag.containsKey(sum-k)){
                c+=tag.get(sum-k);
            }

            if(tag.containsKey(sum)==false){
                tag.put(sum,1);
            }
            else{
                tag.put(sum,tag.get(sum)+1);
            }
           
            
        }
        return c;
    }
}


















