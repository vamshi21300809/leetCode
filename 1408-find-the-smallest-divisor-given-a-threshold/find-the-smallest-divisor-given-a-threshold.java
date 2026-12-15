class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max = nums[0];
        for(int i:nums){
            max = Math.max(i,max);
        }
        int low = 1;
        int high = max;
        while(low <= high){
            int mid = low + (high - low) /2;
            if(sumOfDivisor(nums,mid,threshold) <= threshold){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }

    public int sumOfDivisor(int nums[],int mid,int threshold){
        long sum = 0;
        for(int i=0;i<nums.length;i++){
            sum += (nums[i] + mid - 1) / mid;
            if(sum > threshold){
                return (int)sum;
            }
        }
        return (int)sum;
    }
}