public class p012914 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12914
    // 멀리 뛰기
    // ----------------------------------------------------------------------

    public long solution(int n) {
        int fir = 1;
        int sec = 1;

        for (int i = 2; i <= n; i++) {
            int sum = (fir + sec) % 1234567;
            fir = sec;
            sec = sum;
        }

        return sec;
    }
}