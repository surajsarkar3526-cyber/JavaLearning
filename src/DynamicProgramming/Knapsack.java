package DynamicProgramming;

public class Knapsack {
    public static int Profit(int i, int[] wt, int[] val, int c){
        if(i==wt.length) return 0;
        int skip =  Profit(i+1, wt, val, c);
        if(wt[i] > c) return skip;
        int take = val[i] + Profit(i+1, wt, val, c-wt[i]);
        return Math.max(take,skip);
    }
    public static void main(String[] args) {
        int[] val = {5,3,9,16};
        int[] wt = {1,2,8,10};
        int c = 8;
        System.out.println(Profit(0,wt,val,c));
    }
}
