class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> d = new ArrayDeque();
        for(int i:students){
            d.offer(i);
        }
        int i = 0;
        int c = 0;
        // while(true){
        //     int f = d.poll();
        //     if(f==sandwiches[i]){
        //         c = 0;
        //         i++;
        //     }else{
        //         d.offer(f);
        //         c++;
        //     }
        //     if(c==d.size()){
        //         break;
        //     }
        // }
        for(int j = 0; c!=d.size(); j++){
            int f = d.poll();
            if(f==sandwiches[i]){
                c = 0;
                i++;
            }else{
                d.offer(f);
                c++;
            }

        }
        return d.size();
    }
}