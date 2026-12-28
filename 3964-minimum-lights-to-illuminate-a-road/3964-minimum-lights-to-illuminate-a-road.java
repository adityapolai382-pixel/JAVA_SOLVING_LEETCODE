
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int right = -1;
        int count = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active > 0) {
                right = i;
            } else if (i > right) {
                count++;
                right = Math.min(n - 1, i + 2);
            }
        }

        return count;
    }
}
