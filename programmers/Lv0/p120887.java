public class p120887 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120887
    // k의 개수
    // ----------------------------------------------------------------------

    public int solution(int i, int j, int k) {
        int answer = 0;

        for (int num = i; num <= j; num++) {
            int temp = num;

            while (temp > 0) {
                if (temp % 10 == k) answer++;
                temp /= 10;
            }
        }

        return answer;
    }
}