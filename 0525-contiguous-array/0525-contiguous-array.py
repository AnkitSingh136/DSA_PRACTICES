class Solution:
    def findMaxLength(self, nums: List[int]) -> int:
        for i in range(len(nums)):
            if nums[i]==0:
                nums[i]=-1
        s=0
        result=0
        h={}
        for i in range(len(nums)):
            s+=nums[i]
            if s==0:
                result=max(result,i+1)
            if s not in h:
                h[s]=i
            else:
                result=max(result,i-h[s])
        return result


