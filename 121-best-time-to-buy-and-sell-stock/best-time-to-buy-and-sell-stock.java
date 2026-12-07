class Solution {
    public int maxProfit(int[] prices) {
        int mini=prices[0],n=prices.length;
        int p=0,cost;
        for(int i=1;i<n;i++){
            cost=prices[i]-mini;
            p=Math.max(p,cost);
            mini=Math.min(mini,prices[i]);
        }      return p;
    }
}