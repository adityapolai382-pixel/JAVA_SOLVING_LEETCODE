
import java.util.*;

class Solution {

    int[] parent;
    int[] rank;

    // Find the ultimate parent
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Join two groups
    public void union(int a, int b) {

        int pa = find(a);
        int pb = find(b);

        if (pa == pb) {
            return;
        }

        if (rank[pa] < rank[pb]) {
            parent[pa] = pb;
        }
        else if (rank[pa] > rank[pb]) {
            parent[pb] = pa;
        }
        else {
            parent[pb] = pa;
            rank[pa]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        // Step 1: Initially, every index is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect indices using given pairs
        for (List<Integer> pair : pairs) {

            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        // Step 3: Collect characters belonging to each group
        ArrayList<Character>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {

            int root = find(i);

            if (groups[root] == null) {
                groups[root] = new ArrayList<>();
            }

            groups[root].add(s.charAt(i));
        }

        // Step 4: Sort characters in every group
        for (int i = 0; i < n; i++) {

            if (groups[i] != null) {
                Collections.sort(groups[i]);
            }
        }

        // Step 5: Rebuild the smallest string
        int[] index = new int[n];

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            char ch = groups[root].get(index[root]);

            result.append(ch);

            index[root]++;
        }

        return result.toString();
    }
}
