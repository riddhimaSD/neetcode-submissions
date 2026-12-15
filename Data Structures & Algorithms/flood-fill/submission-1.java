class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int org = image[sr][sc];
        if(org==color) return image;

        Queue<int[]> q = new LinkedList<>();
        image[sr][sc] = color;
        q.offer(new int[]{sr,sc});

        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        
        while(!q.isEmpty()){
            int[] pair = q.poll();
            int row = pair[0];
            int col = pair[1];

            for(int i = 0;i<4;i++){
                int r = row + drow[i];
                int c = col + dcol[i];

                if(r>=0 && c>=0 && r<image.length && c<image[0].length && image[r][c]==org){
                    image[r][c] = color;
                    q.offer(new int[]{r,c});
                }
            }
        }
        return image;
    }
}