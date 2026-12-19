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
    public List<List<String>> accountsMerge(List<List<String>> acc) {
        Map<String, Integer> index = new HashMap<>();
        Map<String, String> name = new HashMap<>();

        int idx = 0;
        for(int i = 0;i<acc.size();i++){
            for(int j = 1;j<acc.get(i).size();j++){
                String email = acc.get(i).get(j);

                name.put(email,acc.get(i).get(0));
                if (!index.containsKey(email)) {
                    index.put(email, idx++);
                }
            }
        }

        DSU dsu = new DSU(idx);

        for(int i = 0;i<acc.size();i++){
            for(int j = 2;j<acc.get(i).size();j++){
                int u = index.get(acc.get(i).get(j-1));
                int v = index.get(acc.get(i).get(j));

                dsu.union(u,v);
            }
        }

        Map<Integer,List<String>> map = new HashMap<>();
        for(String email : index.keySet()){
            int parent = dsu.find(index.get(email));

            map.computeIfAbsent(parent,x->new ArrayList<>()).add(email);
        }

        List<List<String>> ans = new ArrayList<>();
        for(List<String> emails:map.values()){
            Collections.sort(emails);
            String n = name.get(emails.get(0));
            List<String> temp  =new ArrayList<>();
            temp.add(n);
            temp.addAll(emails);
            ans.add(temp);
        }

        return ans;              

    }
}