class Solution {
    public void solve(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        
        for(int i = 0;i<n;i++){
            if(grid[i][0]=='O'){
                q.offer(new int[]{i,0});
                vis[i][0] = true;
            }

            if(grid[i][m-1]=='O'){
                q.offer(new int[]{i,m-1});
                vis[i][m-1] = true;
            }    
        }

        for(int i = 0;i<m;i++){
            if(grid[0][i]=='O'){
                q.offer(new int[]{0,i});
                vis[0][i] = true;
            }

            if(grid[n-1][i]=='O'){
                q.offer(new int[]{n-1,i});
                vis[n-1][i] = true;
            }    
        }

        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};

        while(!q.isEmpty()){
            int[] pair = q.poll();
            int row = pair[0];
            int col = pair[1];

            for(int i = 0;i<4;i++){
                int r = row + drow[i];
                int c = col + dcol[i];

                if(r>=0 && r<n && c>=0 && c<m && grid[r][c]=='O' && !vis[r][c]){
                    vis[r][c] = true;
                    q.offer(new int[]{r,c});
                }
            }
        }

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]=='O' && !vis[i][j]){
                    grid[i][j]='X';
                }
            }
        }
    }
}
