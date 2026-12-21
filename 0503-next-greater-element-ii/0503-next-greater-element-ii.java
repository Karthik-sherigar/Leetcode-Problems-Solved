class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int a[] = new int[nums.length+nums.length];
        
        int k = 0;
        for(int i : nums){
            a[k++] = i;
        }
        for(int i:nums){
            a[k++] = i;
        }
        int r[] = new int[a.length];
        Deque<Integer> d = new ArrayDeque();
        for(int i = a.length-1; i>=0; i--){
            while(!d.isEmpty() && d.peek()<=a[i]){
                d.pop();
            }
            if(!d.isEmpty()){
                r[i] = d.peek();
            }
            if(d.isEmpty()){
                r[i] = -1;
            }
            d.push(a[i]);
        }
        for(int i = 0; i<nums.length; i++){
            nums[i] = r[i];
        }
        return nums;
    }
}