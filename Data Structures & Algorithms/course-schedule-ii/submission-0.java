class Solution {
    public int[] findOrder(int n, int[][] pre) {
        int[] indegree = new int[n];

        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<pre.length;i++){
            indegree[pre[i][0]]++;
            adj.get(pre[i][1]).add(pre[i][0]);
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<n;i++){
            if(indegree[i]==0) {
                q.offer(i);
            }
        }

        int[] ans = new int[n];
        int i = 0;

        while(!q.isEmpty()){
            int node = q.poll();
            ans[i++] = node; 

            for(Integer num:adj.get(node)){
                indegree[num]--;
                if(indegree[num]==0){
                    q.offer(num);
                } 
            }
        }
        return i==n?ans:new int[]{};
    }
}

