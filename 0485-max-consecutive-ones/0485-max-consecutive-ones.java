class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int cons=0;
        int m=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==1){
                cons+=1;
            }
            else{
                cons=0;
            }
            if(m<=cons){
                m=cons;
            }

        }
        return m;
        
    }
}



