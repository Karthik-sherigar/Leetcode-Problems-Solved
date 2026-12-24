class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Integer> d = new ArrayDeque();
        Deque<Integer> r = new ArrayDeque();
        for(int i = 0; i<senate.length(); i++){
            if(senate.charAt(i)=='R'){
                r.offer(i);
            }else{
                d.offer(i);
            }
        }
        int n = senate.length();
        while(!r.isEmpty() && !d.isEmpty()){
            int ra = r.poll();
            int di = d.poll();
            if(ra<di){
                r.offer(ra+n);
            }else{
                d.offer(di+n);
            }
        }
        if(!r.isEmpty()){
            return "Radiant";
        }
        return "Dire";
    }
}