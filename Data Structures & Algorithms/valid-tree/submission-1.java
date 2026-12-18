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
    public boolean validTree(int n, int[][] edges) {
        DSU dsu = new DSU(n);
        int component = n;

        for(int i = 0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];

            if(dsu.find(u)==dsu.find(v)) return false;
            component--;
            dsu.union(u,v);
        }
        if(component!=1) return false;
        return true;
    }
}
