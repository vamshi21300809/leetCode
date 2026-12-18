class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        for(int i : weights){
            low = Math.max(i,low);
            high += i;
        }
        while(low < high){
            int mid = low + (high - low) / 2;
            int need = 1;
            int cur = 0;
            for(int i : weights){
                if(i + cur > mid){
                    need++;
                    cur = 0;
                }
                cur += i;
            }
            if(need > days){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }
        return low;
    }
}