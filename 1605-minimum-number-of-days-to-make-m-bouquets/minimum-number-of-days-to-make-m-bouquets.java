class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if(m * k > bloomDay.length){
            return -1;
        }
        int max = 0,ans = -1;;
        for(int i : bloomDay){
            max = Math.max(i,max);
        }
        int left = 0;
        int right = max;
        while(left <= right){
            int mid = left + (right - left) / 2;
            int count = 0;
            int bouquet = 0;
            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i] <= mid){
                    count++;
                }
                else{
                    count = 0;
                }
                if(count == k){
                    bouquet++;
                    count = 0;
                }
            }
            if(bouquet >= m){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }
        return ans;
    }
}