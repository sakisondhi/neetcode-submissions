class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] maxPassengers = new int[1001];

        for(int i=0; i<trips.length; i++){
            // maxPassengers[trips[i][1]] = Math.max(trips[i][0], maxPassengers[trips[i][1]]);
            // maxPassengers[trips[i][2]] = Math.max(trips[i][0], maxPassengers[trips[i][2]]);
            for(int j=trips[i][1]; j<trips[i][2]; j++){
                maxPassengers[j]+=trips[i][0];
            }
        }
        for(int i=0; i<1001; i++){
            if(maxPassengers[i]>capacity) return false;
        }
        return true;
    }
}

// 1-2
// 2-6
// 3-4
