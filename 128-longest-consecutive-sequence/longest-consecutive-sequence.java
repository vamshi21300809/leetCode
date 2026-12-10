class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i : nums){
            hs.add(i);
        }
        int maxLength=0;
        for(int i : hs){
            if(!hs.contains(i - 1)){
                int currEle = i;
                int length = 1;
                while(hs.contains(currEle + 1)){
                    currEle++;
                    length++;

                }
                maxLength = Math.max(length,maxLength);
            }

        }
        return maxLength;
    }
}