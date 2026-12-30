class Solution {
    public int findMaxLength(int[] nums) {
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                nums[i]=-1;
            }
        }
        HashMap <Integer,Integer> tag= new HashMap<>();
        int prefix_sum=0;
        int m=0;
        for(int i=0;i<nums.length;i++)
        {
            prefix_sum+=nums[i];
            if(prefix_sum==0){
                m=Math.max(m,i+1);
            }
            
            if(tag.containsKey(prefix_sum)==false){
                tag.put(prefix_sum,i);
            }
            else{
                m=Math.max(m,i-tag.get(prefix_sum));
            }
        }
        return m;
    }
}


