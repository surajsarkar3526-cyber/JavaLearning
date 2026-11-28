package Graph;

import java.util.Arrays;

public class networkDelayTime1 {
    public static void main(String[] args) {
        int[][] times = new int[][]{
                {2, 1, 1},
                {2, 3, 1},
                {3, 4, 1}
        };
        int n = 4;
        int k = 2;
        System.out.println(networkDelayTime(times,n,k));
    }
    public static int networkDelayTime(int[][] times, int n, int src) {
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        for(int[] edge : times){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            if(dist[u] != Integer.MAX_VALUE && dist[u]+w < dist[v]){
                dist[v] = dist[u]+w;
            }
        }
        int max = 0;
        for(int i=1; i<=n; i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }
            max = Math.max(max,dist[i]);
        }
        return max;
    }
}