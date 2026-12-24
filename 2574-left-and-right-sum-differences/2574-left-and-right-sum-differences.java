class Solution {
    public int[] leftRightDifference(int[] nums) {
        int lsum=0;
        int[] leftSum=new int[nums.length];
        leftSum[0]=0;
        for (int i=0; i<nums.length-1;i++){
            lsum+=nums[i];
            leftSum[i+1]=lsum;
        }
        int rsum=0;
        int[] rightSum=new int[nums.length];
        rightSum[nums.length-1]=0;
        for(int j=nums.length-1;j>0;j--){
            rsum+=nums[j];
            rightSum[j-1]=rsum;
        }
        int[] answer=new int[nums.length];
        for (int k=0;k<nums.length;k++){
            answer[k]=Math.abs(leftSum[k]-rightSum[k]);
        }
        return answer;
    }
}