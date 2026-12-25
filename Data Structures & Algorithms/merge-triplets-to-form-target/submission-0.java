class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int[] present = new int[3];
        for(int i=0; i<triplets.length; i++){
            if(triplets[i][0] > target[0]
                || triplets[i][1] > target[1]
                || triplets[i][2] > target[2]){
                    continue;
                }
            
            if(triplets[i][0] == target[0]) present[0]=1;
            if(triplets[i][1] == target[1]) present[1]=1;
            if(triplets[i][2] == target[2]) present[2]=1;
        }

        for(int val: present){
            if(val==0) return false;
        }

        return true;
    }
}
