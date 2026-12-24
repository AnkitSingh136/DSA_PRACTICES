class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int m=Integer.MIN_VALUE;
        for(int i=0;i<=nums.length-k;i++)
        {
            int total_sum=0;
            for(int j=i;j<i+k;j++)
            {
                total_sum+=nums[j];

            }
            if(m<=total_sum){
                m=total_sum;
            }
        }
        return (double) m/k;
        
    }
}

