class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return count(arr, r) - count(arr, l - 1);
    }

    public int count(int[] arr, int k) {
        int count = 0;
        int left = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] > k) {
                left = right + 1;
            }

            count += right - left + 1;
        }

        return count;
    }
}