class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder res = new StringBuilder();
        Deque<Character> d = new ArrayDeque();
        for(char c:s.toCharArray()){
            if(!d.isEmpty() && c=='('){
                res.append(c);
                d.push(c);
            }else if(!d.isEmpty() && c==')'){
                d.pop();
                if(!d.isEmpty()){
                    res.append(c);
                }
            }else{
                d.push(c);
            }
        }
        return res.toString();
    }
}