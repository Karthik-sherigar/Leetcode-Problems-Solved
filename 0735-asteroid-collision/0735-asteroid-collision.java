class Solution {
    public int[] asteroidCollision(int[] a) {
        Deque<Integer> st = new ArrayDeque();
        for(int i = 0; i<a.length; i++){
            boolean f = true;
            while(!st.isEmpty() && a[i]<0 && st.peek()>0){
                if(st.peek()+a[i]<0){
                    st.pop();
                }else if(st.peek()+a[i]==0){
                    st.pop();
                    f = false;
                    break;
                }else{
                    f = false;
                    break;
                }
            }
           if (f) {
            st.push(a[i]);
            }
        }
        int[] res = new int[a.length];
        int k = 0;
        while(!st.isEmpty()){
            res[k++] = st.pop();
        }
        int[] r = new int[k];
        int j = 0;
        for(int i = k-1; i>=0; i--){
            r[j++] = res[i];
        }
        return r;
    }
}