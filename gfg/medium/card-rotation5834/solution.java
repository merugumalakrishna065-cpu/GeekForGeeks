class Solution {
    public static ArrayList<Integer> rotation(int n) {
        int[] tree = new int[n + 1];
        int[] ans = new int[n];

        for (int i = 1; i <= n; i++) {
            tree[i] = i & -i;
        }

        int start = 0;

        for (int k = 1; k <= n; k++) {
            int remaining = n - k + 1;

            int rank = (int)(((long) start + k) % remaining);

            int pos = find(tree, rank + 1, n);

            ans[pos - 1] = k;

            for (int i = pos; i <= n; i += i & -i) {
                tree[i]--;
            }

            start = rank;
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int x : ans) {
            result.add(x);
        }

        return result;
    }

    static int find(int[] tree, int rank, int n) {
        int pos = 0;

        for (int step = Integer.highestOneBit(n);
             step > 0; step >>= 1) {

            int next = pos + step;

            if (next <= n && tree[next] < rank) {
                rank -= tree[next];
                pos = next;
            }
        }

        return pos + 1;
    }
}