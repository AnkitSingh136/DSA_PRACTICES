class Solution:
    def containsDuplicate(self, nums: list[int]) -> bool:
        h={}
        for i in range(len(nums)):
            if nums[i] not in h:
                h[nums[i]]=1
            else:
                return True
        return False