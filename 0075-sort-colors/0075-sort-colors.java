class Solution {
    public static int partition(int[] nums, int low, int high){
        int pivot = nums[high];
        int i = low-1;
        for(int j = low; j<high; j++){
            if(nums[j]<pivot){
                i++;
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
            }
        }
        int temp = nums[i+1];
        nums[i+1] = pivot;
        nums[high] = temp;
        return i+1;
    }
    public static void quickSort(int[] nums, int low, int high){
        if(low>=high){
            return;
        }
        int pi = partition(nums, low, high);
        quickSort(nums, pi+1, high);
        quickSort(nums, low, pi-1);
    }
    public void sortColors(int[] nums) {
        quickSort(nums, 0, nums.length-1);
    }
}