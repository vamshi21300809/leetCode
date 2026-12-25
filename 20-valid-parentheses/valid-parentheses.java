class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!stack.isEmpty()){
                char last = stack.peek();
                if((last == '(' && ch == ')') || (last == '{' && ch == '}') || (last == '[' && ch == ']')){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        return stack.isEmpty();
    }
}


// class Solution {
//     public boolean isValid(String s) {
//         Stack<Character> stack = new Stack<>();
//         for(char ch : s.toCharArray()){
//             if(ch == '(' || ch == '[' || ch == '{'){
//                 stack.push(ch);
//             }
//             else if(!stack.isEmpty())
//                 if(ch == ')' && stack.peek() == '(' || ch == ']' && stack.peek() == '[' || ch == '}' && stack.peek() == '{'){
//                     stack.pop();
//                 }
//             }
//         return stack.isEmpty();
//         }
// }