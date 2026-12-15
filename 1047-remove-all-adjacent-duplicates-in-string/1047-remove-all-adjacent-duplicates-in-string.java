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
        String res = "";
        while(!d.isEmpty()){
            res = res+d.pop()+"";
        }
        StringBuilder sb = new StringBuilder(res);
        String r = sb.reverse().toString();
        return r;
    }
}