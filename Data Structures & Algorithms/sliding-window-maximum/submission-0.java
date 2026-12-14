class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Queue<List<Integer>> maxElementQueue = 
                            new PriorityQueue<>(
                                (List<Integer> a, List<Integer> b)->{
                                    return Integer.compare(b.get(0), a.get(0));
                                    });
        
        int[] res = new int[nums.length-k+1];

        for(int i=0; i<k; i++){
            maxElementQueue.add(Arrays.asList(nums[i], i));
        }
        res[0] = maxElementQueue.peek().get(0);

        for(int i=k; i<nums.length; i++){
            maxElementQueue.add(Arrays.asList(nums[i], i));

            while(maxElementQueue.peek().get(1)<i-k+1){
                maxElementQueue.poll();
            }
            res[i-k+1] = maxElementQueue.peek().get(0);
        }

        return res;
        
    }
}
