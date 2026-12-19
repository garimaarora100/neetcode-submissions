class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols= grid[0].length;
        int count =0;
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }
    public void dfs(char[][] grid, int row, int col){
        grid[row][col]='0';
        int[] rd = {-1,1,0,0};
        int[] cd = {0,0,-1,1};
        for(int i=0;i<4;i++){
           int nr=row+rd[i];
           int nc=col+cd[i];
            if(nr>=0 && nr<grid.length && nc>=0&& nc< grid[0].length && grid[nr][nc]=='1'){
                dfs(grid, nr, nc);
            }
        }
    }
}
