public class p120835 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120835
    // 진료순서 정하기
    // ----------------------------------------------------------------------

    public int[] solution(int[] emergency) {
        int[] answer = new int[emergency.length];

        for (int i = 0; i < emergency.length; i++) {
            answer[i] = 1;

            for (int k = 0; k < emergency.length; k++) {
                if (emergency[i] < emergency[k]) answer[i]++;
            }
        }

        return answer;
    }
}