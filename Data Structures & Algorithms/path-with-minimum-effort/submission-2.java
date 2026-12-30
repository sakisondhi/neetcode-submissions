class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int[][] dist = new int[n][m];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // {effort, x, y}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[0][0] = 0;
        pq.offer(new int[]{0, 0, 0});

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int effort = curr[0];
            int x = curr[1];
            int y = curr[2];

            // Skip outdated entries
            if (effort > dist[x][y]) continue;

            // Destination reached
            if (x == n - 1 && y == m - 1) {
                return effort;
            }

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx < 0 || ny < 0 || nx >= n || ny >= m) {
                    continue;
                }

                int diff = Math.abs(heights[nx][ny] - heights[x][y]);

                int newEffort = Math.max(effort, diff);

                if (newEffort < dist[nx][ny]) {
                    dist[nx][ny] = newEffort;
                    pq.offer(new int[]{newEffort, nx, ny});
                }
            }
        }

        return 0;
    }
}