class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE;
        int low=0;
        int high=0;
        int sum=0;
        while(high<nums.length){
            sum=sum+nums[high];
            while(sum>=target){
                int res=high-low+1;
                min=Math.min(res,min);
                sum=sum-nums[low];
                low++;
            }
        
            high++;
             
        }
       
        return min == Integer.MAX_VALUE ? 0 : min;


        
    }
}