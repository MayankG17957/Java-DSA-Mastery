
class Solution {
    public class Pair implements Comparable<Pair> {
        int node;
        int time;

        Pair(int node, int time) {
            this.node = node;
            this.time = time;
        }

        public int compareTo(Pair p) {
            if(this.time == p.time)
                return this.node - p.node;

            return this.time - p.time;
        }
    }

    public int networkDelayTime(int[][] times, int n, int src) {

        List<List<Pair>> adj = new ArrayList<>();

        // Creating adjacency list
        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Filling adjacency list
        for(int i = 0; i < times.length; i++) {
            int a = times[i][0];
            int b = times[i][1];
            int c = times[i][2];

            adj.get(a).add(new Pair(b, c));
        }

        int[] ans = new int[n + 1];
        Arrays.fill(ans, Integer.MAX_VALUE);

        ans[src] = 0;

        PriorityQueue<Pair> p = new PriorityQueue<>();
        p.add(new Pair(src, 0));

        // Dijkstra's Algorithm
        while(!p.isEmpty()) {

            Pair front = p.remove();

            int node = front.node;
            int time = front.time;

            if(time > ans[node]) continue;

            for(Pair neighbor : adj.get(node)) {

                int totalTime = time + neighbor.time;

                if(totalTime < ans[neighbor.node]) {

                    ans[neighbor.node] = totalTime;

                    p.add(new Pair(neighbor.node, totalTime));
                }
            }
        }

        int max = -1;

        for(int i = 1; i <= n; i++) {

            if(ans[i] == Integer.MAX_VALUE)
                return -1;

            max = Math.max(max, ans[i]);
        }

        return max;
    }
}
