import java.util.*;

public class p468379 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/468379
    // 선인장 숨기기
    // ----------------------------------------------------------------------

    public int[] solution(int m, int n, int h, int w, int[][] drops) {
        int[][] rain = new int[m][n];

        for (int row = 0; row < m; row++) {
            Arrays.fill(rain[row], drops.length + 1);
        }

        for (int i = 0; i < drops.length; i++) {
            rain[drops[i][0]][drops[i][1]] = i + 1;
        }

        Deque<Integer> q = new ArrayDeque<>();
        int[][] vertical = new int[m - h + 1][n];

        for (int col = 0; col < n; col++) {
            q.clear();

            for (int row = 0; row < m - h + 1; row++) {
                if (row == 0) {
                    for (int i = 0; i < h; i++) {
                        while (!q.isEmpty() && rain[q.peekLast()][col] > rain[i][col]) q.pollLast();
                        q.offer(i);
                    }
                }

                else {
                    if (q.peek() == row - 1) q.poll();
                    while (!q.isEmpty() && rain[q.peekLast()][col] > rain[row + h - 1][col]) q.pollLast();
                    q.offer(row + h - 1);
                }

                vertical[row][col] = rain[q.peek()][col];
            }
        }

        int best = 0;
        int[] answer = new int[2];

        for (int row = 0; row < m - h + 1; row++) {
            q.clear();

            for (int col = 0; col < n - w + 1; col++) {
                if (col == 0) {
                    for (int i = 0; i < w; i++) {
                        while (!q.isEmpty() && vertical[row][q.peekLast()] > vertical[row][i]) q.pollLast();
                        q.offer(i);
                    }
                }

                else {
                    if (q.peek() == col - 1) q.poll();
                    while (!q.isEmpty() && vertical[row][q.peekLast()] > vertical[row][col + w - 1]) q.pollLast();
                    q.offer(col + w - 1);
                }

                if (vertical[row][q.peek()] > best) {
                    best = vertical[row][q.peek()];
                    answer[0] = row;
                    answer[1] = col;
                }
            }
        }

        return answer;
    }
}