class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int start = 0;
        int end = n-1;

        while(start<=end){
            int middle = start + (end - start)/2;
            if(arr[middle]>arr[middle+1] && arr[middle]>arr[middle-1]){
                return middle;
            }
            if(arr[middle]>arr[middle+1]){
                end = middle;
            }
            if(arr[middle]<arr[middle+1]){
                start = middle;
            }
        }
        return -1;
    }
}