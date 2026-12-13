class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (int[] a, int[] b) -> {
            return Integer.compare(a[0], b[0]);
        });
        int start =  intervals[0][0];
        int end = intervals[0][1];
        int f=0;
        List<List<Integer>> result = new ArrayList<>();

        for(int i=1; i<intervals.length; i++){
            if(intervals[i][0] <= end){
                end = Integer.max(end, intervals[i][1]);
            }
            else{
                List<Integer> li = new ArrayList<>();
                li.add(start);
                li.add(end);
                result.add(li);
                start = intervals[i][0];
                end = intervals[i][1];
                // f=1;
            }
        }
        // if(f==0){
            List<Integer> li = new ArrayList<>();
            li.add(start);
            li.add(end);
            result.add(li);
        // }
        int[][] res = new int[result.size()][2];

        for(int i=0; i<result.size(); i++){
            res[i][0] = result.get(i).get(0);
            res[i][1] = result.get(i).get(1);
        }

        return res;
    }
}
