public class p001829 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/1829
    // 카카오프렌즈 컬러링북
    // ----------------------------------------------------------------------

    int[][] picture;
    int areaSize, m, n;
    boolean[][] visited;

    public void dfs(int row, int col, int color) {
        if (row < 0 || row >= m || col < 0 || col >= n ||
                visited[row][col] || picture[row][col] == 0 || picture[row][col] != color) return;

        visited[row][col] = true;
        areaSize++;

        dfs(row - 1, col, color);
        dfs(row + 1, col, color);
        dfs(row, col - 1, color);
        dfs(row, col + 1, color);
    }

    public int[] solution(int m, int n, int[][] picture) {
        this.m = m;
        this.n = n;
        this.picture = picture;
        visited = new boolean[m][n];
        int numberOfArea = 0;
        int maxSizeOfOneArea = 0;

        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (visited[row][col] || picture[row][col] == 0) continue;
                areaSize = 0;
                numberOfArea++;
                dfs(row, col, picture[row][col]);
                maxSizeOfOneArea = Math.max(maxSizeOfOneArea, areaSize);
            }
        }

        return new int[]{numberOfArea, maxSizeOfOneArea};
    }
}