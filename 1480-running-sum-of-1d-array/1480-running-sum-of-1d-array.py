class Solution:
    def runningSum(self, nums: list[int]) -> list[int]:
        prefix_sum=0
        result=[]
        for i in range(len(nums)):
            prefix_sum+=nums[i]
            result.append(prefix_sum)
        return result
        