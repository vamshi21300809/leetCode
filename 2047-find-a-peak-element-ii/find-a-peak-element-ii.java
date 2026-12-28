class Solution {
    public int[] findPeakGrid(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        int l = 0;
        int r = m - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            int maxRowInd = 0;
            for (int i = 0; i < n; i++) {
                if (mat[i][mid] > mat[maxRowInd][mid]) {
                    maxRowInd = i;
                }
            }
            int left = -1;
            int right = -1;
            if (mid-1 >= 0) {
                left = mat[maxRowInd][mid-1];
            }
            if (mid+1 <= m - 1) {
                right = mat[maxRowInd][mid+1];
            }

            if (mat[maxRowInd][mid] > left && mat[maxRowInd][mid] > right) {
                return new int[] { maxRowInd, mid };
            } else if (left > mat[maxRowInd][mid]) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return new int[] { -1, -1 };
    }

}