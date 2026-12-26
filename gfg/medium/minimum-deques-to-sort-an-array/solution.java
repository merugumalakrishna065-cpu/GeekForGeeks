import java.util.*;

class Solution {
    public int minDeques(int[] arr) {

        int n = arr.length;

        if (n == 0) {
            return 0;
        }

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        int[] bad = new int[n];
        Arrays.fill(bad, -1);

        TreeSet<Integer> seen = new TreeSet<>();

        for (int x : arr) {

            Integer lower = seen.lower(x);
            Integer higher = seen.higher(x);

            if (lower != null && higher != null) {

                int l = Arrays.binarySearch(sorted, lower);
                int h = Arrays.binarySearch(sorted, higher);

                bad[h] = Math.max(bad[h], l);
            }

            seen.add(x);
        }

        int count = 1;
        int start = 0;

        for (int i = 0; i < n; i++) {

            if (bad[i] >= start) {
                count++;
                start = i;
            }
        }

        return count;
    }
}