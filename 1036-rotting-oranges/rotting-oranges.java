class Solution {
    public int orangesRotting(int[][] grid) {
        int row = grid.length, col = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;
        // Step 1: Add all rotten oranges to the queue
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j, 0}); // {row, col, time}
                } else if (grid[i][j] == 1) {
                    freshCount++;
                }
            }
        }
        int time = 0;
        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}}; // up, down, left, right

        // Step 2: BFS traversal
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int x = curr[0], y = curr[1], t = curr[2];
            time = Math.max(time, t);
            for (int[] d : dirs) {
                int nx = x + d[0], ny = y + d[1];
                if (nx >= 0 && ny >= 0 && nx < row && ny < col && grid[nx][ny] == 1) {
                    grid[nx][ny] = 2;
                    freshCount--;
                    queue.add(new int[]{nx, ny, t + 1});
                }
            }
        }
        return freshCount == 0 ? time : -1;
    }
}
