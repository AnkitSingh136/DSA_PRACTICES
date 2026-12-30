class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++)
        {
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                if(nums[i]+nums[j]+nums[k]==0)
                {
                    result.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k])));
                    while(j<k && nums[j]==nums[j+1])
                    {
                        j=j+1;
                    }
                    while(j<k && nums[k]==nums[k-1]){
                        k=k-1;
                    }
                    j=j+1;
                    k=k-1;
                }
                else if(nums[i]+nums[j]+nums[k]>0){
                    k=k-1;
                }
                else{
                    j=j+1;
                }

            }
            while(i<nums.length-2 && nums[i]==nums[i+1])
            {
                i=i+1;
            }
        }
        return result;

    }
}






