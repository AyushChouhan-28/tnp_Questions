class Solution11 {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i <prices.length; i++){
            min = Math.min(prices[i] , min);

            int sum = prices[i] - min;
            profit = Math.max(profit, sum);
        }

        return profit;
    }
}
public class buyAndSell {
  public static void main(String[] args) {
    Solution11 sol = new Solution11();
    int[] arr = {7,6,4,3,1};
    int profit = sol.maxProfit(arr);
    System.out.println(profit);
  }
}
