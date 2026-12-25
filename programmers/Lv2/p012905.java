public class p012905 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12905
    // 가장 큰 정사각형 찾기
    // ----------------------------------------------------------------------

    public int solution(int[][] board) {
        int max = 0;

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (r > 0 && c > 0 && board[r][c] == 1) {
                    int min = Math.min(board[r - 1][c], board[r - 1][c - 1]);
                    min = Math.min(min, board[r][c - 1]);
                    board[r][c] = min + 1;
                }

                max = Math.max(max, board[r][c]);
            }
        }

        return max * max;
    }
}