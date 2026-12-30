class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

       for(int i = 0; i < n; i++) {
          if(matrix[i][0] <= target &&
           target <= matrix[i][m - 1]) {

            int start = 0;
            int end = m - 1;

            while(start <= end) {
            int mid = start + (end - start) / 2;
                 if(matrix[i][mid] == target) {
                    return true;
                }
                else if(matrix[i][mid] < target) {
                    start = mid + 1;
                }
                else {
                    end = mid - 1;
                }
            }
           return false;
        }
    }
      return false;
  }
}
