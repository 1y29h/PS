public class p012924 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12924
    // 숫자의 표현
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int answer = 1;
        int sum = 0;
        int min = 1;

        for (int i = 1; i <= (n + 1) / 2 && i < n; i++) {
            sum += i;

            while (sum > n) {
                sum -= min++;
            }

            if (sum == n) answer++;
        }

        return answer;
    }
}