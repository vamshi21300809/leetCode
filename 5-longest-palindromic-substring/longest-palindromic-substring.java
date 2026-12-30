class Solution {
    public String longestPalindrome(String s) {
        int st=0;
        int ed = 0;
        for(int i=0;i<s.length();i++){
            int odd = round(s,i,i);
            int even = round(s,i,i+1);
            int max_len = Math.max(odd,even);
            if(max_len > ed - st){
                st = i - (max_len - 1) / 2;
                ed = i + max_len / 2;
            }
        }
        return s.substring(st,ed+1);
    }

    private int round(String s,int left,int right){
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return right - left - 1;
    }
}