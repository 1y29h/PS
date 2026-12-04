public class p120813 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120813
    // 짝수는 싫어요
    // ----------------------------------------------------------------------

    public int[] solution(int n) {
        int[] answer = new int[(n + 1) / 2];

        for (int i = 0; i < answer.length; i++) {
            answer[i] = 2 * i + 1;
        }

        return answer;
    }
}