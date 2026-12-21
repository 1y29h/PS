public class p120846 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120846
    // 합성수 찾기
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int answer = 0;

        for (int num = 4; num <= n; num++) {
            for (int divisor = 2; divisor * divisor <= num; divisor++) {
                if (num % divisor == 0) {
                    answer++;
                    break;
                }
            }
        }

        return answer;
    }
}