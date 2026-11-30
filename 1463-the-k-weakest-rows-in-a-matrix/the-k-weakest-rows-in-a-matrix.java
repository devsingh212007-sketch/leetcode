
class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        int[][] arr = new int[m][2];

        for (int i = 0; i < m; i++) {
            int count = 0;
            for (int j = 0; j < n; j++)
                count += mat[i][j];

            arr[i][0] = count;
            arr[i][1] = i;
        }

        java.util.Arrays.sort(arr, (a, b) ->
            a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);

        int[] ans = new int[k];
        for (int i = 0; i < k; i++)
            ans[i] = arr[i][1];

        return ans;
    }
}

