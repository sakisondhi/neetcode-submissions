class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<int[]> posSpeed = new ArrayList<>();

        int n = position.length;

        for(int i=0; i<n; i++){
            int[] arr = new int[2];
            arr[0] = position[i];
            arr[1] = speed[i];
            posSpeed.add(arr);
        }

        Collections.sort(posSpeed, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });

        double[] timeTaken = new double[n];

        for(int i=0; i<n; i++){
            int[] pS = posSpeed.get(i);
            int remainingD = target-pS[0];
            // timeTaken[i] = (remainingD % pS[1]==0) ? remainingD / pS[1] : 
            //                                             remainingD / pS[1] + 1;
            timeTaken[i] =  remainingD / (pS[1]*1.0);
        }

        int uniqueFleet = 1;
        double prevTime = timeTaken[n-1];

        for(int i=n-2; i>=0; i--){
            if(timeTaken[i] <= prevTime) continue;

            uniqueFleet++;
            prevTime = timeTaken[i];
        }

        return uniqueFleet;

    }
}
