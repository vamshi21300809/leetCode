class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0){
            return false;
        }
        int low = 0;
        int high = matrix[0].length-1;
        while(low < matrix.length && high >= 0){
            if(matrix[low][high] == target){
                return true;
            }
            else if(matrix[low][high] > target){
                high--;
            }
            else{
                low++;
            }
        }
        return false;
    }
}
        // for(int i=0;i<matrix.length;i++){
        //     for(int j=0;j<matrix[0].length;j++){
        //         if(matrix[i][j] == target){
        //             return true;
        //         }
        //     }