class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int max=arr[1];
        int ind=1;
    for(int i=2; i<arr.length-1; i++){
        int cur=arr[i];
        if(cur>max){
            max=cur;
            ind=i;
        }
    }
        return ind;
    }
}