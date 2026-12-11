class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {

        HashMap<Integer,Integer> h= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            h.put(nums[i],i);
        }
        for(int i=0;i<op.length;i++){
            int first=op[i][0];
            int second=op[i][1];
            int ind=h.get(first);
            nums[ind]=second;
            h.remove(first);
            h.put(second,ind);
        }
        return nums;
    }
}