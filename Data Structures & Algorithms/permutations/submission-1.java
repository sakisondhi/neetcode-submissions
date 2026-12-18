class Solution {
    public void dfs(int[] nums, List<Integer> currentList,
                        int[] visited, List<List<Integer>> res){
        if(currentList.size()==nums.length){
            List<Integer> perm = new ArrayList(currentList);
            res.add(perm);
            return;
        }
        for(int i=0; i<nums.length; i++){
            if(visited[i]!=1){
                visited[i]=1;
                currentList.add(nums[i]);
                dfs(nums, currentList, visited, res);
                currentList.remove(currentList.size()-1);
                visited[i]=0;
            }
        }
        return;
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, new ArrayList<>(), new int[nums.length], res);

        return res;
    }
}
