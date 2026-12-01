package Graph;

public class NoOfProviences1 {
    public static void main(String[] args) {
        int[][] isConnected = new int[][]{
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };
        System.out.println(findCircleNum(isConnected));
    }
    static int[] parent;
    public static int findCircleNum(int[][] isconnected){
        int n = isconnected.length;
        parent = new int[n+1];
        for(int i=1; i<n; i++){
            parent[i] = i;
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i!=j && isconnected[i][j] == 1){
                    union(i+1, j+1);
                }
            }
        }
        int count = 0;
        for(int i=0; i<n; i++){
            if(parent[i] == i) count++;
        }
        return count;
    }
    public static void union(int a, int c){
        int leaderA = find(a);
        int leaderB = find(c);
        if(leaderA != leaderB){
            parent[leaderB] = leaderA;
        }
    }
    public static int find(int a){
        if(parent[a] == a) return a;
        return find(parent[a]);
    }
}
