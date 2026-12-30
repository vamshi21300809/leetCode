class Solution {
    public int beautySum(String s) {
        int ans = 0;
        for(int i=0;i<s.length();i++){
            int freq[] = new int[26];
            for(int j=i;j<s.length();j++){
                char ch = s.charAt(j);
                freq[ch - 'a']++;
                int max = Integer.MIN_VALUE;
                int min = Integer.MAX_VALUE;
                for(int num : freq){
                    if(num > 0){
                        min = Math.min(min,num);
                        max = Math.max(max,num);
                    }
                }
                ans += max - min;
            }
        }
        return ans;
    }
}