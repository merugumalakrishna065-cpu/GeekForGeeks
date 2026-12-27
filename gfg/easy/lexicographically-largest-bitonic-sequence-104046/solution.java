class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        if (n < 3 || n > 2 * (r - l) + 1) {
            return new int[]{-1};
        }

        int[] arr = new int[n];

        int start = Math.min(r - 1, 2 * r - l - n + 1);

        int i = 0;

        for (int j = start; j <= r; j++) {
            arr[i] = j;
            i++;
        }

        for (int j = r - 1; i < n; j--) {
            arr[i] = j;
            i++;
        }

        return arr;
    }
}