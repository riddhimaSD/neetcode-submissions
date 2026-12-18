class Solution {
    public boolean canFinish(int n, int[][] pre) {
        int[] indegree = new int[n];

        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<pre.length;i++){
            indegree[pre[i][0]]++;
            adj.get(pre[i][1]).add(pre[i][0]);
        }

        int course = 0;

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<n;i++){
            if(indegree[i]==0) {
                q.offer(i);
                course++;
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();

            for(Integer num:adj.get(node)){
                indegree[num]--;
                if(indegree[num]==0){
                    q.offer(num);
                    course++;
                } 
            }
        }
        return course==n?true:false;
    }
}
