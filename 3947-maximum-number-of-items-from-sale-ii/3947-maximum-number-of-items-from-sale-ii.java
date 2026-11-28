class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));
        int mx = 0;
        for (int[] item : items) {
            mx = Math.max(mx, item[0]);
        }
        int[] freq = new int[mx + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        for (int i = 1; i <= mx; i++) {
            if (freq[i] > 0) {
                for (int j = i * 2; j <= mx; j += i) {
                    freq[i] += freq[j];
                }
            }
        }
        long mn = items[0][1];
        long remBudget = budget;
        long ans = 0;
        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];
            if (price > 2 * mn) {
                break;
            }
            long cnt = freq[factor] - 1; 
            long take = Math.min(cnt, remBudget / price);
            ans += take * 2;
            remBudget -= take * price;
        }
        ans += remBudget / mn;
        return (int) ans;
    }
}