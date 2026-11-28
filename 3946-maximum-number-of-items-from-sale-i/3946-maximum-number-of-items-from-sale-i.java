
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] value = new int[n];

        int minPrice = Integer.MAX_VALUE;

        // Calculate the value of each item
        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int free = 0;

            minPrice = Math.min(minPrice, items[i][1]);

            for (int j = 0; j < n; j++) {

                if (i != j && items[j][0] % factor == 0) {
                    free++;
                }
            }

            value[i] = 1 + free;
        }

        // 0/1 Knapsack
        int[] dp = new int[budget + 1];

        for (int i = 0; i <= budget; i++) {
            dp[i] = -1;
        }

        dp[0] = 0;

        for (int i = 0; i < n; i++) {

            int price = items[i][1];

            for (int b = budget; b >= price; b--) {

                if (dp[b - price] != -1) {

                    dp[b] = Math.max(
                        dp[b],
                        dp[b - price] + value[i]
                    );
                }
            }
        }

        // Buy additional copies using remaining budget
        int answer = 0;

        for (int b = 0; b <= budget; b++) {

            if (dp[b] != -1) {

                int extra = (budget - b) / minPrice;

                answer = Math.max(answer, dp[b] + extra);
            }
        }

        return answer;
    }
}
