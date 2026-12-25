class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit = 0;
        int buyPrice = prices[0];

        for (int i = 0; i < prices.length; i++){
            if (prices[i] < buyPrice){
                buyPrice = prices[i];

            }
            int profit = prices[i] - buyPrice;
            maxprofit = Math.max(maxprofit, profit);
            
        }

        
        return maxprofit;
        
    }
}
