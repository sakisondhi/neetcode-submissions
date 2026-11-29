class Solution {
    public int search(int[] nums, int target) {
        if(nums.length == 1){
            if(nums[0]==target) return 0;
            return -1;
        }

        int end = bsFindEnd(nums);

        if(nums[end] >= target && target>=nums[0]){
            return bs(nums, 0, end, target);
        }
        return bs(nums, end+1, nums.length-1, target);
        
    }

    private int bsFindEnd(int[] nums){
        int left = 0, right = nums.length-1;
        // int end=0;
        while(left<right){
            int mid = left + (right-left)/2;

            if(nums[mid] > nums[right]){
                left = mid+1;
            }else{
                right = mid;
            }
        }
        return left == 0 ? nums.length - 1 : left - 1;
    }

    private int bs(int[] nums, int left, int right, int target){
        while(left<=right){
            int mid = left + (right-left)/2;

            if(nums[mid] == target){
                return mid;
            }else if(nums[mid]>target){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return -1;
    }
}

/*
 3 4 5 6 1 2
 0 1 2 3 4 5

 l = 0, r = 5, m = 2
 val[mid] > val[right] {
 left = mid+1;
//  end = mid;
 }
 val[mid] < val[left]  {
 right = mid-1;
//  end = right
 }


 12, 13, 14, 15, 3

*/
