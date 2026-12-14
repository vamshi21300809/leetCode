// class Solution {
//     public boolean search(int[] nums, int target) {
//         int left = 0;
//         int right = nums.length - 1;
//         while(left <= right){
//             int mid = left + (right - left) / 2;
//             if(nums[mid] == target){
//                 return true;
//             }
//             if(nums[left] == nums[mid] && nums[mid] == nums[right]){
//                 left++;
//                 right--;
//             }
//             else if(nums[mid] >= nums[left]){
//                 if(target >= nums[left] && nums[mid] > target){
//                     right = mid - 1;
//                 }
//                 else{
//                     left = mid + 1;
//                 }
//             }
//             else{
//                 if(nums[mid] < target && target <= nums[right]){
//                     left = mid + 1;
//                 }
//                 else{
//                     right = mid - 1;
//                 }
//             }
//         }
//         return false;
//     }
// }

class Solution {
  public boolean search(int[] nums, int target) {
    int l = 0;
    int r = nums.length - 1;

    while (l <= r) {
      final int m = (l + r) / 2;
      if (nums[m] == target)
        return true;
      if (nums[l] == nums[m] && nums[m] == nums[r]) {
        ++l;
        --r;
      } else if (nums[l] <= nums[m]) { // nums[l..m] are sorted
        if (nums[l] <= target && target < nums[m])
          r = m - 1;
        else
          l = m + 1;
      } else { // nums[m..n - 1] are sorted
        if (nums[m] < target && target <= nums[r])
          l = m + 1;
        else
          r = m - 1;
      }
    }

    return false;
  }
}