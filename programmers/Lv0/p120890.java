public class p120890 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120890
    // 가까운 수
    // ----------------------------------------------------------------------

    public int solution(int[] array, int n) {
        int answer = array[0];
        int min = Math.abs(n - answer);

        for (int num : array) {
            int diff = Math.abs(n - num);

            if (diff < min) {
                answer = num;
                min = diff;
            } else if (diff == min) answer = Math.min(num, answer);
        }

        return answer;
    }
}