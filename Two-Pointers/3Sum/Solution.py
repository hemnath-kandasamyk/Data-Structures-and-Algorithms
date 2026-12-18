'''
Problem : Leetcode 15. 3Sum
Approach : Sorting + Two Pointers
TC = O(n²) , SC = O(1)
'''
class Solution(object):
    def threeSum(self, nums):

        n = len(nums)
        nums.sort()

        result = []

        for i in range(n):

            if i>0 and nums[i] == nums[i-1]:
                continue
            
            if nums[i]>0:
                break
            
            left = i+1
            right = n-1

            while left < right :

                total = nums[i]+nums[left]+nums[right]

                if total == 0:

                    result.append([nums[i],nums[left],nums[right]])

                    left +=1
                    right -=1

                    while left < right and nums[left-1] == nums[left] :
                        left +=1
                    
                    while left < right and nums[right] == nums[right+1] :
                        right -=1
                
                elif total < 0 :
                    left +=1
                
                else :
                    right -=1
        return result
