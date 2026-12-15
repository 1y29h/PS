public class p120891 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120891
    // 369게임
    // ----------------------------------------------------------------------

    public int solution(int order) {
        int answer = 0;

        while (order > 0) {
            int num = order % 10;
            if (num != 0 && num % 3 == 0) answer++;
            order /= 10;
        }

        return answer;
    }
}