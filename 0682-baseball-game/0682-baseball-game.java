class Solution {
    public int calPoints(String[] operations) {
        List<Integer> li = new ArrayList();

        for(String s : operations){
            if(s.equals("C")){
                li.remove(li.size()-1);
            }else if(s.equals("D")){
                int ele = li.get(li.size()-1);
                li.add(ele*2);
            }else if(s.equals("+")){
                int last = li.get(li.size()-1);
                int last2 = li.get(li.size()-2);

                li.add(last+last2);
            }else{
                li.add(Integer.parseInt(s));
            }
        }
        int res = 0;
        for(int i:li){
            res+=i;
        }
        return res;
    }
}