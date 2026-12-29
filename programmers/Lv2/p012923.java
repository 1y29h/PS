public class p012923 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12923
    // 숫자 블록
    // ----------------------------------------------------------------------

    public int[] solution(long begin, long end) {
        int[] answer = new int[(int) (end - begin) + 1];

        for (int i = (int) begin; i <= end; i++) {
            if (i == 1) continue;

            int block = 1;

            for (int k = 2; k * k <= i; k++) {
                if (i % k != 0) continue;

                if (i / k > 10000000) block = k;
                else {
                    block = i / k;
                    break;
                }
            }

            answer[i - (int) begin] = block;
        }

        return answer;
    }
}