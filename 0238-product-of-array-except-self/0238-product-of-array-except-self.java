class Solution {
    public int[] productExceptSelf(int[] nums) {
        int lm=1;
        int[] leftM=new int[nums.length];
        leftM[0]=1;
        for (int i=0; i<nums.length-1;i++){
            lm*=nums[i];
            leftM[i+1]=lm;
        }
        int rm=1;
        int[] rightM=new int[nums.length];
        rightM[nums.length-1]=1;
        for(int j=nums.length-1;j>0;j--){
            rm*=nums[j];
            rightM[j-1]=rm;
        }
        int[] answer=new int[nums.length];
        for (int k=0;k<nums.length;k++){
            answer[k]=leftM[k]*rightM[k];
        }
        return answer;
    }
}