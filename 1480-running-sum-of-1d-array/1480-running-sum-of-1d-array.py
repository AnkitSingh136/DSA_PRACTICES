class Solution:
    def runningSum(self, nums: list[int]) -> list[int]:
        result=[]
        s=0
        for i in range(len(nums)):
            s+=nums[i]
            result.append(s)
        return result
    

        