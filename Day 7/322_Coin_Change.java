class Solution {
    public int total(int[] coins, int amount){
        int min = Integer.MAX_VALUE;

        if(amount==0) return 0;
        if(amount<0) return Integer.MAX_VALUE;

        for(int i=0;i<coins.length;i++){
            int call = total(coins,amount-coins[i]);
            if(call != Integer.MAX_VALUE)
                min = Math.min(call+1,min);
        }
        return min;
    }
    public int coinChange(int[] coins, int amount) {
        int min = total(coins,amount);
        return (min == Integer.MAX_VALUE)?-1:min;
    }
}