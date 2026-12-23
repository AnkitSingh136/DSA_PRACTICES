class Solution {
    public int findNumbers(int[] nums) {
        int result=0;
        for(int i=0;i<nums.length;i++)
        {
            int count=0;
            int current=nums[i];
            while(current>0){
                current=current/10;
                count+=1;
            }
            if(count%2==0){
                result+=1;
            }
        }
        return result;
    }
}
























