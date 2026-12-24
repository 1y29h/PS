public class p012902 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12902
    // 3 x n 타일링
    // ----------------------------------------------------------------------

    public int solution(int n) {
        if (n % 2 != 0) return 0;
        if (n == 2) return 3;

        int mod = 1000000007;
        int[] dp = new int[n + 1];
        dp[2] = 3;
        dp[4] = 11;

        for (int i = 6; i <= n; i += 2) {
            long sum = 2 + dp[i - 2] * 3L;

            for (int width = i - 4; width > 0; width -= 2) {
                sum += dp[width] * 2L;
            }

            dp[i] = (int) (sum % mod);
        }

        return dp[n];
    }
}