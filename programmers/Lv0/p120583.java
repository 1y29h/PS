public class p120583 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120583
    // 중복된 숫자 개수
    // ----------------------------------------------------------------------

    public int solution(int[] array, int n) {
        int answer = 0;

        for (int num : array) {
            if (num == n) answer++;
        }

        return answer;
    }
}