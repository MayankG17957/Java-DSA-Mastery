class Solution {
    public int findCircleNum(int[][] adj) {
        int n = adj.length;
        int count = 0;
        boolean []vis = new boolean[n];
        for(int i = 0; i <n ;i++){
            if(!vis[i]){
                bfs(i ,adj,vis);
                count++;
            }
        }
        return count;
    }
    public void bfs(int i , int[][] adj , boolean[] vis){
        vis[i] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size() > 0){
            int front = q.remove();
            for(int j =0 ; j < adj.length; j++){
                if(!vis[j] && adj[front][j] == 1){
                    q.add(j);
                    vis[j] =true;
                }
            }
        }
    }
}