class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        //==========Method 1=================

        // for(int i=0; i<mat.length; i++){
        //     for(int j=0; j<mat[0].length; j++){
        //         if(i == j){
        //             sum += mat[i][j]; // Primary Diagonal
        //         }else if( i+j == mat.length-1){
        //             sum += mat[i][j]; // Secondary Diagonal
        //         }
        //     }
        // }

        //==========Method 2=================
        for(int i=0; i<mat.length; i++){
            //Primary Diagonal
            sum +=mat[i][i]; 

            //Secondary Diagonal
            if( i != mat.length-1-i){
                sum += mat[i][mat.length-1-i];
            }
        }

        return sum;
    }
}