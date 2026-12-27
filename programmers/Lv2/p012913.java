public class p012913 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12913
    // 땅따먹기
    // ----------------------------------------------------------------------

    int solution(int[][] land) {
        for (int r = 1; r < land.length; r++) {
            land[r][0] += Math.max(land[r - 1][1], Math.max(land[r - 1][2], land[r - 1][3]));
            land[r][1] += Math.max(land[r - 1][0], Math.max(land[r - 1][2], land[r - 1][3]));
            land[r][2] += Math.max(land[r - 1][0], Math.max(land[r - 1][1], land[r - 1][3]));
            land[r][3] += Math.max(land[r - 1][0], Math.max(land[r - 1][1], land[r - 1][2]));
        }

        int answer = 0;
        for (int value : land[land.length - 1]) {
            answer = Math.max(answer, value);
        }
        return answer;
    }
}