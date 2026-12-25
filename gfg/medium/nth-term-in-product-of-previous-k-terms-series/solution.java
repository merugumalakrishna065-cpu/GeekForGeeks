class Solution {

    long power(long a, long b) {
        long ans = 1;
        long mod = 1000000007;

        while(b > 0) {
            if(b % 2 == 1)
                ans = ans * a % mod;

            a = a * a % mod;
            b = b / 2;
        }

        return ans;
    }

    public int findNthTerm(int n, int[] arr) {
        long mod = 1000000007;
        int k = arr.length;

        int[] result = new int[n+1];

        long product = 1;
        int zero = 0;

        for(int i = 0; i < k; i++) {
            result[i] = (int)((arr[i] % mod + mod) % mod);

            if(result[i] == 0)
                zero++;
            else
                product = product * result[i] % mod;
        }

        for(int i = k; i <= n; i++) {

            result[i] = zero > 0 ? 0 : (int)product;

            int old = result[i-k];

            if(old == 0)
                zero--;
            else
                product = product * power(old, mod-2) % mod;

            if(result[i] == 0)
                zero++;
            else
                product = product * result[i] % mod;
        }

        return result[n];
    }
}