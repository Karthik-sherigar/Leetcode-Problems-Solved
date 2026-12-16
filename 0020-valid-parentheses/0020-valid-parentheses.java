class Solution {
    public boolean isValid(String s) {
        Deque<Character> d = new ArrayDeque();
        for(char c:s.toCharArray()){
            if(c=='(' || c=='{' || c=='['){
                d.push(c);
            }else{
                if(d.isEmpty()){
                    return false;
                }
                char top = d.pop();
                if((c==')' && top!='(') || (c=='}' && top!='{') || (c==']' && top!='[')){
                    return false;
                }
            }
        }
        return d.isEmpty();
    }
}