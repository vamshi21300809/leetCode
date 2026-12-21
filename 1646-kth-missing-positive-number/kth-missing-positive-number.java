class Solution {
    public int findKthPositive(int[] arr, int k) {
        int left = 0;
        int right = arr.length;
        int count = 0;
        while(left < right){
            int mid = left + ( right - left) / 2 ;
            if(arr[mid] - 1 - mid < k){
                left = mid + 1;
            }
            else{
                right = mid;
            }
        }
        return left + k;
    }
}