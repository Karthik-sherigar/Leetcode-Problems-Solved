class Solution {
    public int secondHighest(String s) {
        Queue<Integer> q = new PriorityQueue();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int d = c-'0';
                if(q.contains(d)){
                    continue;
                }
                q.offer(d);
                if(q.size()>2){
                    q.poll();
                }
            }
        }
        if(q.size()<2){
            return -1;
        }
        return q.peek();
    }
}