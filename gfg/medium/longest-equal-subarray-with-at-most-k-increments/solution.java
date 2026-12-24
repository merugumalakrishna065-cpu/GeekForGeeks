class Solution {
    public int longestEqualK(int[] arr, int k) {
        int maxLength = 1;
        for (int i = 0; i < arr.length; i++) {
            int max = arr[i];
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                max = Math.max(max, arr[j]);
                sum = sum + arr[j];
                int length = j - i + 1;
                long operations = (long) max * length - sum;
                if (operations <= k) {
                    maxLength = Math.max(maxLength, length);
                } else {
                    break;
                }
            }
        }
        return maxLength;
    }
}