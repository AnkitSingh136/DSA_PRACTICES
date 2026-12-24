class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int s=0;
        for(int i=0;i<k;i++)
        {
            s+=nums[i];
        }
        int m=s;
        int j=0;
        for(int i=k;i<nums.length;i++)
        {
            s+=nums[i]-nums[j];
            j+=1;
            if(m<=s){
                m=s;
            }

        }

       return (double) m/k; 
    }
}