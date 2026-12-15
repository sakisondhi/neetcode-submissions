class Solution {
    // 1,2,3,4,5,3
    // 0
    public int findDuplicate(int[] nums) { 
        int slow = 0, fast=0;
        do{
            slow = nums[slow];
            fast = nums[nums[fast]];
        }while(slow!=fast);
        slow=0;

        while(nums[slow]!=nums[fast]){
            slow = nums[slow];
            fast = nums[fast];
        }

        return nums[slow];

    }
}
