class Solution {
    public void dfs(int[] nums, List<Integer> currentList,
                        int[] visited, Set<List<Integer>> set, int curr){
        if(curr==nums.length){
            List<Integer> perm = new ArrayList(currentList);
            Collections.sort(perm);
            set.add(perm);
            return;
        }
        dfs(nums, currentList, visited, set, curr+1);

        visited[curr]=1;
        currentList.add(nums[curr]);
        dfs(nums, currentList, visited, set, curr+1);
        currentList.remove(currentList.size()-1);
        visited[curr]=0;
        
        // for(int i=0; i<nums.length; i++){
        //     if(visited[i]!=1){
        //         visited[i]=1;
        //         currentList.add(nums[i]);
        //         dfs(nums, currentList, visited, set);
        //         currentList.remove(currentList.size()-1);
        //         visited[i]=0;
        //     }
        // }
        return;
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();
        dfs(nums, new ArrayList<>(), new int[nums.length], set, 0);

        List<List<Integer>> res = new ArrayList<>();
        for(List<Integer> li: set){
            res.add(li);
        }
        return res;
    }
}
