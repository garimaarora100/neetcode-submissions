

class Solution {

    int rows, cols;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        rows = heights.length;
        cols = heights[0].length;

        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Start DFS from Pacific borders
        for (int c = 0; c < cols; c++) {
            dfs(0, c, heights, pacific);
        }

        for (int r = 0; r < rows; r++) {
            dfs(r, 0, heights, pacific);
        }

        // Start DFS from Atlantic borders
        for (int c = 0; c < cols; c++) {
            dfs(rows - 1, c, heights, atlantic);
        }

        for (int r = 0; r < rows; r++) {
            dfs(r, cols - 1, heights, atlantic);
        }

        // Find common cells
        List<List<Integer>> result = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (pacific[r][c] && atlantic[r][c]) {

                    result.add(Arrays.asList(r, c));

                }
            }
        }

        return result;
    }

    public void dfs(int r, int c, int[][] heights, boolean[][] visited) {

        visited[r][c] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {

            int nr = r + dr[i];
            int nc = c + dc[i];

            // Check boundaries
            if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) {
                continue;
            }

            // Already visited
            if (visited[nr][nc]) {
                continue;
            }

            // Reverse water flow condition
            if (heights[nr][nc] >= heights[r][c]) {

                dfs(nr, nc, heights, visited);

            }
        }
    }
}
