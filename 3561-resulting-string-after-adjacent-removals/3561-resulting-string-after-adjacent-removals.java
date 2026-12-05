class Solution {
    public String resultingString(String st) {
        Stack<Character> s = new Stack();
        for(char c:st.toCharArray()){
            if(!s.isEmpty()){
                int top = s.peek();
                if(Math.abs(top-c)==1){
                    s.pop();
                }
                else if(c=='a' && top=='z' || c=='z' && top=='a'){
                    s.pop();
                }else{
                    s.push(c);
                }
            }
            else{
                    s.push(c);
                }
            
        }
        StringBuilder sb = new StringBuilder();
        for(char c: s){
            sb.append(c);
        }
        return sb.toString();
    }
}