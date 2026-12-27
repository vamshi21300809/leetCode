class Solution {
    public String removeOuterParentheses(String s) {
        String st = "";
        int level = 0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                if(level > 0){
                    st += ch;
                }
                level++;
            }
            else{
                level--;
                if(level > 0){
                    st += ch;
                }
            }
        }
        return st;
    }
}