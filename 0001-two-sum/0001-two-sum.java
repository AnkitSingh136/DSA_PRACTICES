class Solution {
    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer,Integer> h=new HashMap<>();
    int[] result=new int[2];
        for(int i =0;i<nums.length;i++)
        {
            int rem=target-nums[i];
            if(h.containsKey(rem)){
                result[0]=i;
                result[1]=h.get(rem);
            }
            h.put(nums[i],i);

        }
         return result;   
    }
   
}
