class Solution {
    Set<List<Integer>> res;
    public void combinations(int currIndex, int[][] blocked, List<Integer> positions){
        int n = blocked.length;
        if(currIndex==n){
            res.add(List.copyOf(positions));
            return;
        }

        // boolean emptyPos=false;
        

        for(int i=0; i<n; i++){
            if(blocked[currIndex][i]==1) continue;
            // emptyPos = true;

            positions.add(i);
            List<int[]> visited = new ArrayList<>();
            for(int j=0; j<n; j++){
                if(blocked[j][i]==0){
                    blocked[j][i]=1;
                    visited.add(new int[]{j, i});
                }
                // if(blocked[currIndex][j]==0){
                //     blocked[currIndex][j]=1;
                //     visited.add(new int[]{currIndex, j});
                // }
            }
            int x = currIndex-1, left=i-1, right=i+1;
            while(x>=0){
                if(left>=0){
                    if(blocked[x][left]==0){
                        blocked[x][left]=1;
                        visited.add(new int[]{x, left});
                    }
                    left--;
                }
                if(right<n){
                    if(blocked[x][right]==0){
                        blocked[x][right]=1;
                        visited.add(new int[]{x, right});
                    }
                    right++;
                }
                x--;
            }
            x=currIndex+1;
            left=i-1; right=i+1;
            while(x<n){
                if(left>=0){
                    if(blocked[x][left]==0){
                        blocked[x][left]=1;
                        visited.add(new int[]{x, left});
                    }
                    left--;
                }
                if(right<n){
                    if(blocked[x][right]==0){
                        blocked[x][right]=1;
                        visited.add(new int[]{x, right});
                    }
                    right++;
                }
                x++;
            }

            combinations(currIndex+1, blocked, positions);

            positions.remove(positions.size()-1);
            for(int[] pos: visited){
                blocked[pos[0]][pos[1]]=0;
            }
        }

        // if(!emptyPos) return;

        
    }
    public List<List<String>> solveNQueens(int n) {
        int[][] blocked = new int[n][n];
        res = new HashSet<>();

        combinations(0, blocked, new ArrayList<>());

        List<List<String>> finalResult = new ArrayList<>();        
        for(List<Integer> li : res){
            List<String> comb = new ArrayList<>();
            for(int i=0; i<n; i++){
                int pos = li.get(i);
                StringBuffer sb = new StringBuffer("");
                for(int j=0; j<n; j++){
                    if(j==pos) sb.append("Q");
                    else sb.append(".");
                }
                String s = sb.toString();
                comb.add(s);
            }
            finalResult.add(comb);
        }
        return finalResult;
    }
}
