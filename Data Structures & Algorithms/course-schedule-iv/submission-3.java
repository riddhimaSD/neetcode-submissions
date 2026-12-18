// BitSet Based
class Solution {
    public List<Boolean> checkIfPrerequisite(int n, int[][] pre, int[][] queries) {
        int[] indegree = new int[n];

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        for (int[] p : pre) {
            adj.get(p[0]).add(p[1]);
            indegree[p[1]]++;
        }

        BitSet[] preq = new BitSet[n];

        for (int i = 0; i < n; i++)
            preq[i] = new BitSet(n);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int next : adj.get(node)) {
                preq[next].set(node);
                preq[next].or(preq[node]);

                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        List<Boolean> ans = new ArrayList<>();

        for (int[] query : queries) {
            ans.add(preq[query[1]].get(query[0]));
        }

        return ans;
    }
}


// // Floyd Warshall
// class Solution {
//     public List<Boolean> checkIfPrerequisite(int n, int[][] pre, int[][] queries) {
//         boolean[][] reach = new boolean[n][n];

//         for (int[] p : pre) {
//             reach[p[0]][p[1]] = true;
//         }

//         for (int k = 0; k < n; k++) {
//             for (int i = 0; i < n; i++) {
//                 for (int j = 0; j < n; j++) {
//                     reach[i][j] |= reach[i][k] && reach[k][j];
//                 }
//             }
//         }

//         List<Boolean> ans = new ArrayList<>();

//         for (int[] query : queries) {
//             ans.add(reach[query[0]][query[1]]);
//         }

//         return ans;
//     }
// }

// // Topo + list of sets
// class Solution {
//     public List<Boolean> checkIfPrerequisite(int n, int[][] pre, int[][] queries) {
//         int[] indegree = new int[n];

//         List<List<Integer>> adj = new ArrayList<>();
//         for(int i = 0;i<n;i++){
//             adj.add(new ArrayList<>());
//         }

//         for(int i = 0;i<pre.length;i++){
//             indegree[pre[i][1]]++;
//             adj.get(pre[i][0]).add(pre[i][1]);
//         }

//         Queue<Integer> q = new LinkedList<>();
//         for(int i = 0;i<n;i++){
//             if(indegree[i]==0) {
//                 q.offer(i);
//             }
//         }

//         List<Set<Integer>> preq = new LinkedList<>();
//         for(int i = 0;i<n;i++){
//             preq.add(new HashSet<>());
//         }

//         while(!q.isEmpty()){
//             int node = q.poll();

//             for(Integer num:adj.get(node)){
//                 indegree[num]--;
//                 preq.get(num).add(node);
//                 preq.get(num).addAll(preq.get(node));
//                 if(indegree[num]==0){
                    
//                     q.offer(num);
//                 } 
//             }
//         }
//         List<Boolean> ans = new ArrayList<>();

//         for(int i = 0;i<queries.length;i++){
//             int u = queries[i][0];
//             int v = queries[i][1];

//             if(preq.get(v).contains(u)) ans.add(true);
//             else ans.add(false);
//         }

//         return ans;
//     }
// }