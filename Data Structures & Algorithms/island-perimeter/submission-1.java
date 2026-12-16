class Solution {
    public int islandPerimeter(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();

        boolean[][] vis = new boolean[n][m];

        boolean start = true;
        for(int i = 0;i<n && start;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]==1){
                    q.offer(new int[]{i,j});
                    vis[i][j] = true;
                    start = false;
                    break;
                }
            }
        }

        int peri = 0;
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int[] pair = q.poll();
            int row = pair[0];
            int col = pair[1];

            int nei = 0;
            for(int i = 0;i<4;i++){
                int r = row + drow[i];
                int c = col + dcol[i];

                if(r>=0 && c>=0 && r<n && c<m && grid[r][c]==1){
                    nei++;
                    if(!vis[r][c]){
                        vis[r][c] = true;
                        q.offer(new int[]{r,c});
                    }
                }
            }
            peri += (4-nei);
        }
        return peri;
    }
}