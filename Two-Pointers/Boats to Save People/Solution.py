# 881. Boats to Save People
class Solution(object):
    def numRescueBoats(self, people, limit):

        left = 0
        right = len(people) -1
        boat = 0
        people.sort()

        while left <= right :
            if people[left] + people[right] <= limit :
                left +=1
            boat+=1
            right-=1

        return boat 
