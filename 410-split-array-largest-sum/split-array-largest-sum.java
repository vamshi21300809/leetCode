class Solution {

    private boolean canFit(int nums[],int high,int k){
        int count = 1;
        int sum = 0;
        for(int num: nums){
            if((sum + num) > high){
                count++;
                sum = num;
            }
            else{
                sum += num;
            }
        }
        return count <= k;
    }

    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        if(n < k){
            return 0;
        }
        int min = 0;
        int max = 0;
        for(int i : nums){
            min = Math.max(min,i);
            max += i;
        }
        int sol = 0;
        while(min <= max){
            int mid = min + (max - min) / 2;
            if(canFit(nums,mid,k)){
                sol = mid;
                max = mid - 1;
            }
            else{
                min = mid + 1;
            }
        }
        return sol;
    }
}