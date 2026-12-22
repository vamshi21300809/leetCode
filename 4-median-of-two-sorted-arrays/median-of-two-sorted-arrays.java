class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2,nums1);
        }

        int len1 = nums1.length;
        int len2 = nums2.length;
        int left = 0;
        int right = len1;
        while(left <= right){
            int mid1 = (right + left) / 2;
            int mid2 = (len1 + len2 + 1) / 2 - mid1;
            
            int minLeft1 = (mid1 == 0) ? Integer.MIN_VALUE : nums1[mid1 - 1];
            int maxRight1 = (mid1 == len1) ? Integer.MAX_VALUE : nums1[mid1];
            int minLeft2 = (mid2 == 0) ? Integer.MIN_VALUE : nums2[mid2 - 1];
            int maxRight2 = (mid2 == len2) ? Integer.MAX_VALUE : nums2[mid2];
            if(minLeft1 <= maxRight2 && minLeft2 <= maxRight1){
                if((len1 + len2) % 2 == 0){
                    return( Math.max(minLeft1,minLeft2) + Math.min(maxRight1,maxRight2)) / 2.0;
                }
                else{
                    return (double)Math.max(minLeft1,minLeft2);
                }
            }
            else if(minLeft1 > maxRight2){
                right = mid1 - 1;
            }
            else{
                left = mid1 + 1;
            }
        }
        return 0.0;


        // int arr[] = new int[nums1.length+nums2.length];
        // int j = 0;
        // for(int i : nums1){
        //     arr[j++] = i;
        // }
        // for(int i : nums2){
        //     arr[j++] = i;
        // }
        // Arrays.sort(arr);
        // int left = 0;
        // int right = arr.length-1;
        // if(arr.length % 2 == 0){
        //     int mid = (left + right) / 2;
        //     return (double)(arr[mid] + arr[mid+1])/2;
        // }
        // int mid = (left + right) / 2;
        // return (double)arr[mid];
    }
}