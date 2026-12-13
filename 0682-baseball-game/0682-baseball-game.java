class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> stack = new Stack();
        for(int i = 0; i<operations.length; i++){
            if(operations[i].equals("C")){
                stack.pop();
            }else if(operations[i].equals("D")){
                int top = stack.peek()*2;
                stack.push(top);
            }else if(operations[i].equals("+")){
                int top1 = stack.pop();
                int top2 = stack.pop();
                int sum = top1+top2;
                stack.push(top2);
                stack.push(top1);
                stack.push(sum);
            }else{
                stack.push(Integer.parseInt(operations[i]));
            }
        }
        int res = 0;
        while(!stack.isEmpty()){
            res+=stack.pop();
        }
        return res;
    }
}