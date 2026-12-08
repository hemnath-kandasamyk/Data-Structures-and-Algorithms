// 2256. Minimum Average Difference

class Solution {
    public int minimumAverageDifference(int[] nums) {
      
        int n = nums.length;
        int minindex = 0;
        
        long suffix = nums[n-1];
        long prefix = nums[0];
        long result = Long.MAX_VALUE;
      
        for(int i=n-2;i>0;i--){
            suffix+=nums[i];
        }
      
        for(int i=0;i<n-1;i++){
          
            if(i>0){
                prefix+=nums[i];
            }
          
            long temp = (Math.abs(prefix/(i+1) - suffix/(n-i-1)));
            suffix-=nums[i+1];
          
            if(result>temp){
                result = temp;
                minindex = i;
            }
        }
      
        return (result>((nums[n-1]+prefix)/n))?n-1:minindex;
    }
}
