class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int i=0; 
        int j=arr.length-1;
        int mid=-1;
        while(i<j){
             mid =i+(j-i)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                return mid;
            }else if(arr[mid]<arr[mid-1] && arr[mid]>arr[mid+1]){
                j=mid;
            }else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
                i=mid;
            }
        }
        return mid;
    }
}