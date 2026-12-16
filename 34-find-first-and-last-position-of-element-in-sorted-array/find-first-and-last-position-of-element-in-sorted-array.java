class Solution {
    public int[] searchRange(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
         int k=0;
        int l=nums.length-1;
        int first=-1;
        int last=-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(nums[mid]==target){
                first=mid;
                j=mid-1;
            }else if(nums[mid]<target){
                i=mid+1;
                
            }else{
                j=mid-1;
            }


        }
        while(k<=l){
            int mid=k+(l-k)/2;
            if(nums[mid]==target){
                last=mid;
                k=mid+1;
            }else if(nums[mid]>target){
                l=mid-1;
                
            }else{
                k=mid+1;
            }


        }
        return new int[]{first,last};
    }
}