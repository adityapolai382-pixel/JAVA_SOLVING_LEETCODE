
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long maxSum = 0;
        long minSum = 0;

        int[] stack = new int[n];
        int top;

        // Calculate sum of subarray maximums
        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] < nums[i])) {

                int mid = stack[top--];

                int left = top == -1 ? -1 : stack[top];
                int right = i;

                maxSum += (long) nums[mid]
                        * (mid - left)
                        * (right - mid);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        // Calculate sum of subarray minimums
        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] > nums[i])) {

                int mid = stack[top--];

                int left = top == -1 ? -1 : stack[top];
                int right = i;

                minSum += (long) nums[mid]
                        * (mid - left)
                        * (right - mid);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return maxSum - minSum;
    }
}
