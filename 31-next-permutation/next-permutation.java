class Solution {
    public void nextPermutation(int[] nums) {
        int i=nums.length-2;
        while(i>=0 && nums[i]>=nums[i+1])
        {
            i--;
        }
        if(i==-1)
        {
            reverse(nums,0,nums.length-1);
            return;
        }
        for(int j=nums.length-1;j>i;j--)
        {
            if(nums[j]>nums[i])
            {
                int t=nums[j];
                nums[j]=nums[i];
                nums[i]=t;
                break;
            }
        }
        reverse(nums,i+1,nums.length-1);
    }
    void reverse(int[] arr,int l,int h)
    {
        while(l<h)
        {
            int t=arr[l];
            arr[l]=arr[h];
            arr[h]=t;
            l++;
            h--;
        }
    }
}