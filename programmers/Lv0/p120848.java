public class p120848 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120848
    // 팩토리얼
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int factorial = 1;
        int answer = 1;

        while (factorial * (answer + 1) <= n) {
            answer++;
            factorial *= answer;
        }

        return answer;
    }
}