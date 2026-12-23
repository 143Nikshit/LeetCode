class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        //  Case 1 (0, m-1)
        // int row=0, col=matrix.length-1;
        // while(row<matrix.length && col>=0){
        //     if(matrix[row][col]==target){
        //         return true;
        //     }else if(target < matrix[row][col]){
        //         col--;
        //     }else {
        //         row++;
        //     }
        // }

        // Case 2 (n-1, 0)
        // int row=matrix.length-1, col=0;
        // while(row>=0 && col<matrix.length){
        //     if(matrix[row][col]==target){
        //         return true;
        //     }else if(target < matrix[row][col]){
        //         row--;
        //     }else {
        //         col++;
        //     }
        // }


        // Method 3
        int row = matrix.length;
        int col = matrix[0].length;

        int start = 0;
        int end = row * col - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            int midElement = matrix[mid / col][mid % col];

            if (midElement == target) {
                return true;
            }
            else if (target < midElement) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return false;
    }
}