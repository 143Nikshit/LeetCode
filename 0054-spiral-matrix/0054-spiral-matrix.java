class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> ans = new ArrayList<>();

        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <= endCol){

            //Top
            for(int j=startCol; j<=endCol; j++){
                // System.out.print(matrix[startRow][j]);
                ans.add(matrix[startRow][j]);
            }

            //Right
            for(int i=startRow+1; i<=endRow; i++){
                //System.out.print(matrix[i][endCol]);
                ans.add(matrix[i][endCol]);
            }

            //Bottom
            for(int j=endCol-1; j>=startCol; j--){
                if(startRow == endRow){
                    break;
                }
                //System.out.print(matrix[endRow][j]);
                ans.add(matrix[endRow][j]);
            }

            //Right
            for(int i=endRow-1; i>=startRow+1; i--){
                if(startCol == endCol){
                    break;
                }
                //System.out.print(matrix[i][startCol]);
                ans.add(matrix[i][startCol]);
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
        return ans;
    }
}