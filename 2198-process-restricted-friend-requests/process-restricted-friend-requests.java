class Solution {
    int[] parent;
    int[] rank;

    int find(int x){
        if(x == parent[x]) return x;

        return parent[x] = find(parent[x]);
    }

    void Union(int x, int y){
        int xParent = find(x);
        int yParent = find(y);

        if(xParent == yParent){
            return;
        }

        if(rank[xParent] > rank[yParent]){
            parent[yParent] = xParent;
        }else if(rank[xParent] < rank[yParent]){
            parent[xParent] = yParent;
        }else{
            parent[xParent] = yParent;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        int m = requests.length;
        boolean[] result = new boolean[m];

        for(int i = 0; i < m; i++){
            int u = requests[i][0];
            int v= requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriend = true;

            // if they are in different group
            if(rootU != rootV){
                for(int[] restriction : restrictions){
                    int rootX = find(restriction[0]);
                    int rootY = find(restriction[1]);

                    // one restricated person in U's group, the other in V's group
                    if((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)){
                        canBeFriend = false;
                        break;
                    }
                }
            }

            if(canBeFriend){
                Union(u, v);
            }

            result[i] = canBeFriend;
        }
        return result;
    }
}