class Solution {
    private boolean check(int[] nums, int mid){
        boolean leftSmaller = mid == 0 
                || nums[mid - 1] < nums[mid];

        boolean rightSmaller = mid == nums.length - 1 
                || nums[mid + 1] < nums[mid];

        return leftSmaller && rightSmaller;
    }
    public int findPeakElement(int[] nums) {
        int left = 0, right = nums.length-1;

        while(left<=right){
            int mid = left + (right-left)/2;

            if(check(nums, mid)) return mid;

            if (mid < nums.length - 1 
                    && nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return 0;
    }
}