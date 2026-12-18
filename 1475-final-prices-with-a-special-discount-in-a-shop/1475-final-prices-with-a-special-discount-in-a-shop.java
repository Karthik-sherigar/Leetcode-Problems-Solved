class Solution {
    public int[] finalPrices(int[] prices) {
        Deque<Integer> d = new ArrayDeque();
        int res[] = new int[prices.length];
        for(int i = prices.length-1; i>=0; i--){
            while(!d.isEmpty() && d.peek()>prices[i]){
                d.pop();
            }
            if(!d.isEmpty()){
                res[i] = prices[i]-d.peek();
            }
            if(d.isEmpty()){
                res[i] = prices[i];
            }
            d.push(prices[i]);
        }
        return res;
    }
}