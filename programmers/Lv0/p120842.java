public class p120842 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120842
    // 2차원으로 만들기
    // ----------------------------------------------------------------------

    public int[][] solution(int[] num_list, int n) {
        int[][] answer = new int[num_list.length / n][n];

        for (int start = 0; start < num_list.length; start += n) {
            for (int col = 0; col < n; col++) {
                answer[start / n][col] = num_list[start + col];
            }
        }

        return answer;
    }
}