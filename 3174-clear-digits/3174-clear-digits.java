class Solution {
    public String clearDigits(String s) {
        Deque<Character> d = new ArrayDeque();
        for(char c: s.toCharArray()){
            if(!d.isEmpty() && !Character.isLetter(c)){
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