class Solution {
    boolean carPooling(int[][] trips, int capacity) {
        Arrays.sort(trips, (a, b) -> Integer.compare(a[1], b[1]));
        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );
        int passengers = 0;

        for (int[] trip : trips) {
            int people = trip[0], from = trip[1], to = trip[2];

            while (!heap.isEmpty() && heap.peek()[0] <= from) {
                passengers -= heap.poll()[1];
            }

            passengers += people;
            if (passengers > capacity) return false;
            heap.offer(new int[]{to, people});
        }
        return true;
    }
}