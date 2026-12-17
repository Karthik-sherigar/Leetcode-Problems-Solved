class Solution {
    public int trap(int[] height) {
        int left = 0;
        int leftMax = Integer.MIN_VALUE;
        int right = height.length-1;
        int rightMax = Integer.MIN_VALUE;
        int water = 0;

        while(left<=right){
            if(height[left]<=height[right]){
                leftMax = Math.max(height[left], leftMax);
                water += leftMax-height[left];
                left++;
            }else{
                rightMax = Math.max(height[right], rightMax);
                water += rightMax-height[right];
                right--;
            }
        }
        return water;
    }
}