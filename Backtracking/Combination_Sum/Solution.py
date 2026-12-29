# 39. Combination Sum
class Solution(object):
    def combinationSum(self, candidates, target):
        result = []
      
        def recursion(nums,index,target,temp):
            if target < 0 :
                return
              
            if target == 0:
                result.append(list(temp))
                return
              
            for i in range(index,len(candidates)):
                temp.append(nums[i])
                recursion(nums,i,target-nums[i],temp)
                temp.pop()
              
        recursion(candidates,0,target,[])
        return result
