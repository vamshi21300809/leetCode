class Solution {
    public int maxFrequency(int[] nums, int k){
        Arrays.sort(nums);
        int left = 0;
        int ans = 0;
        long curr = 0;
        for(int i=0;i<nums.length;i++){
            long target = nums[i];
            curr += target;
            while((i - left + 1) * target - curr > k){
                curr -= nums[left];
                left++;
            }
            ans = Math.max(ans,i - left + 1);
        }
        return ans;
    }
}