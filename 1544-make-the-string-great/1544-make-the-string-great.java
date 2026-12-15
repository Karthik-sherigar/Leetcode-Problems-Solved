class Solution {
    public String makeGood(String s) {
        Deque<Character> d = new ArrayDeque();
        for(char c:s.toCharArray()){
           
            if(!d.isEmpty()&&Math.abs((int)d.peek()-(int)c)==32){
                d.pop();
            }else{
                d.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!d.isEmpty()){
            sb.append(d.pop());
        }
        return sb.reverse().toString();
    }
}