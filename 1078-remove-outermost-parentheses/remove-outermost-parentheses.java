class Solution {
    public String removeOuterParentheses(String s) {
        int level = 0;
        StringBuilder st = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(ch == '('){
                if(level > 0){
                    st.append(ch);
                }
                level++;
            }
            else{
                level--;
                if(level > 0){
                    st.append(ch);
                }
            }
        }
        return st.toString();
    }
}