class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
       Deque<Integer> q = new ArrayDeque();
       for(int i = 0; i<tickets.length; i++){
            q.offer(i);
       }
       int count= 0;
        while(!q.isEmpty() && tickets[k]!=0){
            int first = q.poll();
            tickets[first] = tickets[first]-1;
            count++;
            if(tickets[first]!=0){
                q.offer(first);
            }
            if(tickets[k]==0){
                break;
            }
        }
        return count;
    }
}