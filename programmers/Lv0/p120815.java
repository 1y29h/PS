public class p120815 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120815
    // 피자 나눠 먹기 (2)
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int result = 1;

        while (6 * result % n != 0) {
            result++;
        }

        return result;
    }
}