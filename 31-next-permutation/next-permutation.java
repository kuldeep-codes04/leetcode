class Solution {
    public void nextPermutation(int[] nums) {
        int ind=-1;
        int n=nums.length-1;
        for(int i=n-1; i>=0; i--){
            if(nums[i]<nums[i+1]){
                ind=i;
                break;
            }
        }
        if(ind==-1){
            Arrays.sort(nums,0,n+1);
            return;
        }
        for(int i=n; i>ind; i--){
            if(nums[i]>nums[ind]){
                int temp=nums[i];
                nums[i]=nums[ind];
                nums[ind]=temp;
                break;
            }
        }
        Arrays.sort(nums,ind+1,n+1);

        
        
    }
}