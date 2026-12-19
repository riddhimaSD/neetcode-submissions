// DFS
class Solution {
    class Pair{
        String node;
        double weight;
        Pair(String n,double w){
            node = n;
            weight = w;
        }
    }
    public boolean dfs(String str1,String str2,Map<String,ArrayList<Pair>> map,Set<String> vis,double[] ans){
        vis.add(str1);
        if(str1.equals(str2)) return true;
        ArrayList<Pair> adj = map.get(str1);

        for(Pair p:adj){
            String node = p.node;
            double w = p.weight;
            if(!vis.contains(node)){
                ans[0]*=w;
                if(dfs(node,str2,map,vis,ans)) return true;
                ans[0]/=w;
            }
        }  
        return false;  
    }
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String,ArrayList<Pair>> map = new HashMap<>();
        
        for(int i = 0;i<equations.size();i++){
            String str1 = equations.get(i).get(0);
            String str2 = equations.get(i).get(1);
            double w = values[i];

            map.computeIfAbsent(str1,k->new ArrayList<>()).add(new Pair(str2,w));
            map.computeIfAbsent(str2,k->new ArrayList<>()).add(new Pair(str1,(1/w)));
        }

        double[] ans = new double[queries.size()];

        for(int i = 0;i<queries.size();i++){
            String str1 = queries.get(i).get(0);
            String str2 = queries.get(i).get(1);
            
            if(!map.containsKey(str1) || !map.containsKey(str2)){
                ans[i] = -1;
                continue;
            }

            Set<String> vis = new HashSet<>();
            double[] temp = {1.0};
            if(dfs(str1,str2,map,vis,temp)) ans[i] = temp[0];
            else ans[i] = -1;
            
        }
        return ans;
    }
}



// // weighted dsu
// class Solution {
//     class DSU {
//         int[] parent;
//         int[] size;
//         double[] weight;

//         DSU(int n) {
//             parent = new int[n];
//             size = new int[n];
//             weight = new double[n];

//             for (int i = 0; i < n; i++) {
//                 parent[i] = i;
//                 size[i] = 1;
//                 weight[i] = 1.0;
//             }
//         }

//         int find(int x) {
//             if (parent[x] != x) {
//                 int oldParent = parent[x];

//                 parent[x] = find(oldParent);
//                 weight[x] *= weight[oldParent];
//             }

//             return parent[x];
//         }

//         void union(int a, int b, double value) {
//             int ra = find(a);
//             int rb = find(b);

//             if (ra == rb) return;

//             double wa = weight[a];
//             double wb = weight[b];

//             if (size[ra] >= size[rb]) {
//                 parent[rb] = ra;
//                 weight[rb] = wa / (value * wb);
//                 size[ra] += size[rb];
//             } else {
//                 parent[ra] = rb;
//                 weight[ra] = (value * wb) / wa;
//                 size[rb] += size[ra];
//             }
//         }

//         double query(int a, int b) {
//             if (find(a) != find(b)) return -1.0;

//             return weight[a] / weight[b];
//         }
//     }

//     public double[] calcEquation(
//         List<List<String>> equations,
//         double[] values,
//         List<List<String>> queries
//     ) {
//         Map<String, Integer> index = new HashMap<>();

//         int idx = 0;

//         for (List<String> eq : equations) {
//             for (String variable : eq) {
//                 if (!index.containsKey(variable)) {
//                     index.put(variable, idx++);
//                 }
//             }
//         }

//         DSU dsu = new DSU(idx);

//         for (int i = 0; i < equations.size(); i++) {
//             int a = index.get(equations.get(i).get(0));
//             int b = index.get(equations.get(i).get(1));

//             dsu.union(a, b, values[i]);
//         }

//         double[] ans = new double[queries.size()];

//         for (int i = 0; i < queries.size(); i++) {
//             String a = queries.get(i).get(0);
//             String b = queries.get(i).get(1);

//             if (!index.containsKey(a) || !index.containsKey(b)) {
//                 ans[i] = -1.0;
//             } else {
//                 ans[i] = dsu.query(index.get(a), index.get(b));
//             }
//         }

//         return ans;
//     }
// }
