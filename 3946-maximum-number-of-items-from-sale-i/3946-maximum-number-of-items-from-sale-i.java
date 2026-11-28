class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }
        int[] dp = new int[budget + 1];
        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];
            int cnt = 0;
            for (int k = 0; k < n; k++) {
                if (items[k][0] % factor == 0) {
                    cnt++;
                }
            }
            for (int j = budget; j >= price; j--) {
                dp[j] = Math.max(dp[j], dp[j - price] + cnt);
            }
        }
        int ans = 0;
        for (int j = 0; j <= budget; j++) {
            int extraCopies = (budget - j) / minPrice;
            ans = Math.max(ans, dp[j] + extraCopies);
        }
        return ans;
    }
}