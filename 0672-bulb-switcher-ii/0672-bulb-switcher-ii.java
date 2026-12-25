import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        Set<String> set = new HashSet<>();
        set.add("1".repeat(n));

        for (int p = 0; p < presses; p++) {
            Set<String> next = new HashSet<>();

            for (String s : set) {
                for (int b = 1; b <= 4; b++) {
                    char[] arr = s.toCharArray();

                    for (int i = 0; i < n; i++) {
                        int bulb = i + 1;

                        if (b == 1 ||
                            (b == 2 && bulb % 2 == 0) ||
                            (b == 3 && bulb % 2 == 1) ||
                            (b == 4 && (bulb - 1) % 3 == 0)) {

                            arr[i] = arr[i] == '1' ? '0' : '1';
                        }
                    }

                    next.add(new String(arr));
                }
            }

            set = next;
        }

        return set.size();
    }
}