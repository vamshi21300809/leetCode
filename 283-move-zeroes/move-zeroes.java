class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int j = 0;
        for(int i : nums){
            if(i != 0){
                nums[j++] = i;
            }
        }
        for(int i=j;i<n;i++){
            nums[i] = 0;
        }
    }
}