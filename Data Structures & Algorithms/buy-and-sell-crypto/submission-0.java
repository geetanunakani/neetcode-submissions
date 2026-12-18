class Solution {
    public int maxProfit(int[] prices) {
         int n = prices.length;
         int costPrice=prices[0];
        int profit=0;
        for(int i=0;i<n;i++){
            if(prices[i]>costPrice){
                 int temp=prices[i]-costPrice;
                profit=Math.max(temp,profit);
            }
            else{
                costPrice=prices[i];
            }
        }
  return profit;

    }
}


/*class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=prices[j]-prices[i];
                profit=Math.max(temp,profit);
            }
        }
        return profit;
}
}
*/
/*class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int min = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < n; i++) {

            // If we sell today
            int profit = prices[i] - min;
            if (profit > maxProfit) {
                maxProfit = profit;
            }

            // Update minimum so far
            if (prices[i] < min) {
                min = prices[i];
            }
        }

        return maxProfit;
    }
}
*/
/*
class Solution {
    public int maxProfit(int[] prices) {
      int n=prices.length;
      int min=prices[0],max=prices[n-1],index=0;
      for(int i=0;i<n;i++){
        if(min>prices[i]){
            min=prices[i];
            index=i;
        }
      }
      if(index==n-1){
        return 0;
      }
      else{
      for(int i=index;i<n;i++){
        if(max<prices[i]){
            max=prices[i];
        }
      }
      }
      return max-min;  
    }
}*/