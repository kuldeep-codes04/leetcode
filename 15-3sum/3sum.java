class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0; i<nums.length-2; i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int left=i+1;
            int rigth=nums.length-1;
            while(left<rigth){
            int s=nums[left]+nums[rigth];
            int sum=-nums[i];
            if(sum==s){
                result.add(Arrays.asList(nums[i], nums[left], nums[rigth]));
                left++;
                rigth--;
                while(left<nums.length && nums[left]==nums[left-1]){
                    left++;
                }
                while(rigth>0 && nums[rigth]==nums[rigth+1]){
                    rigth--;
                }
            }
            else if(sum<s){
                rigth--;
            }
            else{left++;}
           
        }
        
    }
    return result;
}}