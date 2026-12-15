class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> d = new ArrayDeque();
        for(char c:s.toCharArray()){
            if(!d.isEmpty() && d.peek()==c){
                d.pop();
            }else{
                d.push(c);
            }
        }
        StringBuilder res = new StringBuilder();
        while(!d.isEmpty()){
            res.append(d.pop());
        }
        String r = res.reverse().toString();
        return r;
    }
}