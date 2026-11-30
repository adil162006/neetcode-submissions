class Solution {

    int[] x = {-1, 1, 0, 0};
    int[] y = {0, 0, -1, 1};

    boolean isValid(int i, int j, int n, int m) {
        return i >= 0 && j >= 0 && i < n && j < m;
    }

    void dfs(char[][] a, int i, int j, int n, int m) {
        a[i][j] = '#';

        for (int k = 0; k < 4; k++) {
            int row = i + x[k];
            int col = j + y[k];

            if (isValid(row, col, n, m) && a[row][col] == 'O') {
                dfs(a, row, col, n, m);
            }
        }
    }

    public void solve(char[][] a) {
        int n = a.length;
        int m = a[0].length;

        // first row
        for (int j = 0; j < m; j++) {
            if (a[0][j] == 'O') dfs(a, 0, j, n, m);
        }

        // last row
        for (int j = 0; j < m; j++) {
            if (a[n - 1][j] == 'O') dfs(a, n - 1, j, n, m);
        }

        // first col
        for (int i = 0; i < n; i++) {
            if (a[i][0] == 'O') dfs(a, i, 0, n, m);
        }

        // last col
        for (int i = 0; i < n; i++) {
            if (a[i][m - 1] == 'O') dfs(a, i, m - 1, n, m);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (a[i][j] == '#') a[i][j] = 'O';
                else a[i][j] = 'X';
            }
        }
    }
}