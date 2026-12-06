class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] vis = new boolean[n];
        vis[0] = true;
        bfs(rooms,vis,0);
        for(boolean ele : vis){
            if(ele == false) return false;
        }
        return true;
    }
    public void bfs(List<List<Integer>> rooms, boolean[] vis , int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        while(q.size()>0){
           int front = q.remove();
           for(int ele : rooms.get(front)){
            if(!vis[ele]){
                vis[ele] = true;
                q.add(ele);
            }
           }
        }

    }
}