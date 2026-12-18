// DSU 
class Solution {
    class DSU{
        int[] parent;
        int[] size;
        DSU(int n){
            parent = new int[n];
            size = new int[n];
            for(int i = 0;i<n;i++){
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x){
            if(parent[x]==x){
                return parent[x];
            }
            return parent[x] = find(parent[x]);
        }

        void union(int u,int v){
            int pu = find(u);
            int pv = find(v);

            if(pu==pv) return;

            if(size[pu]>size[pv]){
                size[pu]+=size[pv];
                parent[pv] = pu;
            }
            else{
                size[pv]+=size[pu];
                parent[pu] = pv;
            }
        }
    }
    public void solve(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        DSU dsu = new DSU(n*m+1); // dummy node--> n*m

        int[] drow = {0,1};
        int[] dcol = {1,0};

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]=='O'){
                    if(i==0 || j==0 || i==n-1 || j==m-1){
                        dsu.union(n*m,m*i+j);
                    }
                    for(int k = 0;k<2;k++){
                        int r = i + drow[k];
                        int c = j + dcol[k];

                        if(r>=0 && r<n && c>=0 && c<m && grid[r][c]=='O') dsu.union(r*m+c,i*m+j);
                    }
                }
            }
        }

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j]=='O' && dsu.find(n*m)!=dsu.find(i*m+j)){
                    grid[i][j] = 'X';
                } 
            }
        }
    }
}




// //Multi Source BFS
// class Solution {
//     public void solve(char[][] grid) {
//         int n = grid.length;
//         int m = grid[0].length;

//         boolean[][] vis = new boolean[n][m];
//         Queue<int[]> q = new LinkedList<>();
        
//         for(int i = 0;i<n;i++){
//             if(grid[i][0]=='O'){
//                 q.offer(new int[]{i,0});
//                 vis[i][0] = true;
//             }

//             if(grid[i][m-1]=='O'){
//                 q.offer(new int[]{i,m-1});
//                 vis[i][m-1] = true;
//             }    
//         }

//         for(int i = 0;i<m;i++){
//             if(grid[0][i]=='O'){
//                 q.offer(new int[]{0,i});
//                 vis[0][i] = true;
//             }

//             if(grid[n-1][i]=='O'){
//                 q.offer(new int[]{n-1,i});
//                 vis[n-1][i] = true;
//             }    
//         }

//         int[] drow = {-1,0,1,0};
//         int[] dcol = {0,1,0,-1};

//         while(!q.isEmpty()){
//             int[] pair = q.poll();
//             int row = pair[0];
//             int col = pair[1];

//             for(int i = 0;i<4;i++){
//                 int r = row + drow[i];
//                 int c = col + dcol[i];

//                 if(r>=0 && r<n && c>=0 && c<m && grid[r][c]=='O' && !vis[r][c]){
//                     vis[r][c] = true;
//                     q.offer(new int[]{r,c});
//                 }
//             }
//         }

//         for(int i = 0;i<n;i++){
//             for(int j = 0;j<m;j++){
//                 if(grid[i][j]=='O' && !vis[i][j]){
//                     grid[i][j]='X';
//                 }
//             }
//         }
//     }
// }

