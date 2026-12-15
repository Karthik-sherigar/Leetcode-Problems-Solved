class Solution {
    public String removeStars(String s) {
        Deque<Character> d = new ArrayDeque();
        for(char c:s.toCharArray()){
            if(!d.isEmpty() && c=='*'){
                d.pop();
            }else{
                d.push(c);
            }
        }
        StringBuilder res = new StringBuilder();
        while(!d.isEmpty()){
            res.append(d.pop());
        }
        return res.reverse().toString();
    }
}