// Last updated: 30/12/2026, 09:50:59
1class Solution {
2    public int maxProfit(int[] prices) {
3        int buyprice = prices[0];
4        int profit = 0;
5        for(int i = 1; i < prices.length; i++){
6            if(prices[i] < buyprice){
7                buyprice = prices[i];
8            }
9            else if(prices[i] - buyprice > profit){
10                profit = prices[i] - buyprice;
11            }
12        }
13        return profit;
14    }
15}