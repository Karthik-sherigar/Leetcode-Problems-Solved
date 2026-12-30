class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList();
        Map<String, Integer>map = new HashMap();
        for(String i:arr){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        for(String i: arr){
            if(map.get(i)==1){
                list.add(i);
            }
        }
        if(list.size()>=k){
            return list.get(k-1);
        }else
        return "";
    }
}