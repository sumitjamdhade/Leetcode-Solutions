class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalRows = matrix.length;
        int totalCols = matrix[0].length;
        int row = 0;
        int col = totalCols - 1;


        while(row < totalRows && col >= 0) {
            
            int curr = matrix[row][col];
            if(curr ==  target)
                return true;
            else if(curr > target)
                col--;

            else
                row++; 
        }
        return false;
    }
}
