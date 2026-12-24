class Solution {
    public int maxDepth(String s) {
        int max = 0;
        int count = 0;
        for(char ch : s.toCharArray()){
            count += ch == '(' ? 1 : ch == ')' ? -1 : 0;
            max = Math.max(count,max);
            // if(ch == '('){
            //     count++;
            //     max = Math.max(count,max);
            // }
            // else if(ch == ')'){
            //     count--;
            // }
        }
        return max;
    }
}