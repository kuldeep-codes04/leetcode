class Solution {
    public int[] productExceptSelf(int[] nums) {
        int left[]=new int[nums.length];
        int rigth[]=new int[nums.length];
        int answer[]=new int[nums.length];
        left[0]=nums[0];
        rigth[nums.length-1]=nums[nums.length-1];
        int pl=nums[0];
        int pr=nums[nums.length-1];
        for(int i=1; i<nums.length; i++){
            left[i]=left[i-1]*nums[i];
        }
        for(int i=nums.length-2; i>=0; i--){
            rigth[i]=rigth[i+1]*nums[i];
        }
        answer[0]=rigth[1];
        answer[nums.length-1]=left[nums.length-2];
        for(int i=1; i<nums.length-1; i++){
            answer[i]=left[i-1]*rigth[i+1];
        }
        return answer;

        
    }
}