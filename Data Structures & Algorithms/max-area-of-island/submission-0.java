class Solution {
    public int bfs(int[][] grid, boolean[][] vis, int i,int j){
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i,j});
        vis[i][j] = true;

        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};

        int area = 1;

        while(!q.isEmpty()){
            int[] pair = q.poll();
            int row = pair[0]; 
            int col = pair[1]; 

            for(int k = 0;k<4;k++){
                int r = row + drow[k];
                int c = col + dcol[k];

                if(r>=0 && r<n && c>=0 && c<m && grid[r][c]==1 && !vis[r][c]){
                    q.offer(new int[]{r,c});
                    vis[r][c] = true;
                    area++;
                }
            }
        }
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];
        int ans = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]==1 && !vis[i][j]){
                    ans = Math.max(ans,bfs(grid,vis,i,j));
                }
            }
        }
        return ans;
    }
}
