class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> tag=new HashMap<>();
        for (int i=0; i<nums.length; i++){
            if(tag.containsKey(nums[i])){
                tag.put(nums[i],tag.get(nums[i])+1);
            }
            else{
                tag.put(nums[i],1);
            }
        }
        for (int j=0; j<nums.length; j++){
            if(tag.get(nums[j])>nums.length/3){
                if(ans.contains(nums[j])==false){
                    ans.add(nums[j]);
                }
                
            
            }
        }
        return ans;
    }
}