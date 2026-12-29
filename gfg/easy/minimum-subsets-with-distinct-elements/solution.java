import java.util.Arrays;

class Solution {
    public int minSubsets(int[] arr) {

        Arrays.sort(arr);

        int count = 1;
        int answer = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                count = 1;
            }

            if (count > answer) {
                answer = count;
            }
        }

        return answer;
    }
}