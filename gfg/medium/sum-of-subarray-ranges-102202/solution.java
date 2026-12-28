class Solution {
    public int subarrayRanges(int[] arr) {
        return (int)(solve(arr, true) - solve(arr, false));
    }

    public long solve(int[] arr, boolean max) {
        int n = arr.length;
        int[] st = new int[n];
        int top = -1;
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n ||
                  (max ? arr[st[top]] < arr[i]
                       : arr[st[top]] > arr[i]))) {

                int mid = st[top--];
                int left = top == -1 ? -1 : st[top];

                sum += (long) arr[mid] *
                       (mid - left) * (i - mid);
            }

            if (i < n) {
                st[++top] = i;
            }
        }

        return sum;
    }
}