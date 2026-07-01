class Solution {
    int n;
    int[][] directions = { { -1, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 } };

    boolean check(int[][] manhattanGrid, int minDiff) {
        Queue<int[]> que = new LinkedList<>();
        boolean[][] vis = new boolean[n][n];

        que.add(new int[] { 0, 0 });
        vis[0][0] = true;

        if (manhattanGrid[0][0] < minDiff) {
            return false;
        }

        while (!que.isEmpty()) {
                int[] curr = que.poll();
                int curr_i = curr[0];
                int curr_j = curr[1];

                if (curr_i == n - 1 && curr_j == n - 1) {
                    return true;
                }

                for (int[] direction : directions) {
                    int new_i = curr_i + direction[0];
                    int new_j = curr_j + direction[1];
                    if (new_i >= 0 && new_j >= 0 && new_i < n && new_j < n && !vis[new_i][new_j]) {
                        if (manhattanGrid[new_i][new_j] < minDiff) {
                            continue;
                        }
                    que.add(new int[] { new_i, new_j });
                    vis[new_i][new_j] = true;
                }
            }
        }

        return false;
    }

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        n = grid.size();

        int[][] manhattanGrid = new int[n][n];
        Queue<int[]> que = new LinkedList<>();
        boolean[][] vis = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid.get(i).get(j) == 1) {
                    que.add(new int[] { i, j });
                    vis[i][j] = true;
                }
            }
        }
        int level = 0;
        while (!que.isEmpty()) {
            int size = que.size();
            while (size-- > 0) {
                int curr[] = que.poll();
                int curr_i = curr[0];
                int curr_j = curr[1];
                manhattanGrid[curr_i][curr_j] = level;

                for (int[] direction : directions) {
                    int new_i = curr_i + direction[0];
                    int new_j = curr_j + direction[1];
                    if (new_i < 0 || new_j < 0 || new_i >= n || new_j >= n || vis[new_i][new_j]) {
                        continue;
                    }
                    que.add(new int[] { new_i, new_j });
                    vis[new_i][new_j] = true;
                }
            }
            level++;
        }

        int low = 0;
        int mid = 0;
        int high = 400;

        int result = 0;

        while (low <= high) {
            mid = low + (high - low) / 2;
            if (check(manhattanGrid, mid)) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;

    }
}