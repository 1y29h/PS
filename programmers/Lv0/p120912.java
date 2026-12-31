public class p120912 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120912
    // 7의 개수
    // ----------------------------------------------------------------------

    public int solution(int[] array) {
        int answer = 0;

        for (int num : array) {
            while (num > 0) {
                if (num % 10 == 7) answer++;
                num /= 10;
            }
        }

        return answer;
    }
}