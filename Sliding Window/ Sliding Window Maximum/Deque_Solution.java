// 239. Sliding Window Maximum
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        Deque<Integer> queue = new ArrayDeque<>();
        int n = nums.length;
        int[] result = new int[n-k+1];
        int index = 0;

        for(int i=0;i<n;i++){

            while(!queue.isEmpty() && nums[queue.peekLast()]<nums[i]){
                queue.removeLast();
            }
            queue.addLast(i);
            
            while(!queue.isEmpty() && queue.peekFirst()<=i-k){
                queue.removeFirst();
            }

            if(i>=k-1){
                result[index++] = nums[queue.peekFirst()];
            }

        }

        return result;
    }
}
