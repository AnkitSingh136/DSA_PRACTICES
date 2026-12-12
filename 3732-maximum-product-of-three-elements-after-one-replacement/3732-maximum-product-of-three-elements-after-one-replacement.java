class Solution {
    public long maxProduct(int[] nums) {
        int m1=0;
        int m2=0;
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=Math.abs(nums[i]);
            if(nums[i]>m1){
                m2=m1;
                m1=nums[i];
            }
            else if(nums[i]>m2){
                m2=nums[i];
            }

        }
        return (long) m1*m2*100000;
        
    }
}