class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> d = new ArrayDeque();
        for(String s:operations){
            if(s.equals("C")){
                d.pop();
            }else if(s.equals("D")){
                int d1 = d.peek()*2;
                d.push(d1);
            }else if(s.equals("+")){
                int top = d.pop();
                int top2 = d.peek();
                int sum = top+top2;
                d.push(top);
                d.push(sum);
            }else{
                d.push(Integer.parseInt(s));
            }
        }
        int res = 0;
        while(!d.isEmpty()){
            res = res+d.pop();
        }
        return res;
    }
}