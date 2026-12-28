class Solution {
    public int findTheWinner(int n, int k) {
        int count = 0;
        Deque<Integer> d = new ArrayDeque();
        for(int i = 1; i<=n; i++){
            d.offer(i);
        }
        while(d.size()!=1){
            int t = d.poll();
            count++;
            if(count!=k){
                d.offer(t);
            }else{
                count = 0;
            }
        }
        return d.peek();
    }
}