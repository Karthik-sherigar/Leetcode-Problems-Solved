class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int res[] = new int[temperatures.length];
        Deque<Integer> d = new ArrayDeque();
        for(int i = temperatures.length-1; i>=0; i--){
            while(!d.isEmpty() && temperatures[d.peek()]<=temperatures[i]){
                d.pop();
            }
            if(!d.isEmpty()){
                res[i] = d.peek()-i;
            }
            // if(d.isEmpty()){
            //     res[i]=0;
            // }
            d.push(i);
        }
        return res;
    }
}