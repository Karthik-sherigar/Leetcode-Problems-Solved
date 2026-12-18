class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] res = new int[nums1.length];
        int k = 0;
        Deque<Integer> d = new ArrayDeque();
        Map<Integer, Integer> map = new HashMap();

        for(int i = nums2.length-1; i>=0; i--){
            while(!d.isEmpty() && d.peek()<=nums2[i]){
                d.pop();
            }
            if(d.isEmpty()){
                map.put(nums2[i], -1);
            }
            if(!d.isEmpty()){
                map.put(nums2[i], d.peek());
            }
            d.push(nums2[i]);
        }
        for(int ele: nums1){
            res[k++] = map.get(ele);
        }
        return res;
    }
}