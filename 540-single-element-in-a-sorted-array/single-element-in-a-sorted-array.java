class Solution {
    public int singleNonDuplicate(int[] nums) {
        
        int bit=0;
        for(int i=0; i<nums.length; i++){
            bit=bit^nums[i];
        }
        return bit;
    }
}