
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Find frequency of every factor
        int[] freq = new int[n + 1];

        long minPrice = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            freq[items[i][0]]++;

            minPrice = Math.min(minPrice, items[i][1]);
        }

        // Step 2: Calculate gain for every factor
        int[] gain = new int[n + 1];

        for (int f = 1; f <= n; f++) {

            int total = 0;

            // Count items whose factors are multiples of f
            for (int j = f; j <= n; j += f) {
                total += freq[j];
            }

            // Exclude the current item itself
            gain[f] = total - 1;
        }

        // Step 3: Store beneficial double-value purchases
        int[][] deals = new int[n][2];

        int count = 0;

        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            if (gain[factor] > 0 && price < 2 * minPrice) {

                deals[count][0] = price;
                deals[count][1] = gain[factor];

                count++;
            }
        }

        // Step 4: Sort deals by increasing price
        Arrays.sort(deals, 0, count,
            (a, b) -> Integer.compare(a[0], b[0]));

        // Step 5: Buy the cheapest double-value deals
        long remaining = budget;
        long answer = 0;

        for (int i = 0; i < count; i++) {

            int price = deals[i][0];
            int available = deals[i][1];

            // How many deals can we afford?
            long buy = Math.min(available, remaining / price);

            // Each deal gives 2 copies
            answer += buy * 2;

            remaining -= buy * price;
        }

        // Step 6: Spend remaining budget on cheapest item
        answer += remaining / minPrice;

        return (int) answer;
    }
}
