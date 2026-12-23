public class p012900 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12900
    // 2 x n 타일링
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int fir = 1;
        int sec = 2;
        int answer = 0;

        if (n == 1) return fir;
        if (n == 2) return sec;

        for (int i = 3; i <= n; i++) {
            answer = (fir + sec) % 1000000007;
            fir = sec;
            sec = answer;
        }

        return answer;
    }
}