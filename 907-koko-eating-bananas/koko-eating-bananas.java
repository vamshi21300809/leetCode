class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = piles[0];
        for(int i : piles){
            high = Math.max(high,i);
        }
        int ans = high;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(speed(piles,mid) <= h){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }

    public long speed(int piles[],int mid){
        long speedSum = 0;
        for(int i : piles){
            speedSum += (long)i / mid;
            if(i % mid != 0){
                speedSum++;
            }
        }
        return speedSum;
    }
}