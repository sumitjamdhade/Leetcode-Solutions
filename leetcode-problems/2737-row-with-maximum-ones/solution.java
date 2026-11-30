class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int totalRows = mat.length;
        int totalCols = mat[0].length;
        int currMax = -1;
        int rowOfMax = -1;
        int[] ans;

        for(int row = 0; row < totalRows; row++) {
            int numberOfOccurence = 0;
            //find the number of ones in thr row;
            for(int col = 0; col < totalCols; col++){
                
                if(mat[row][col] == 1){
                    numberOfOccurence++;
                }
            }
            if(numberOfOccurence > currMax){
                currMax = numberOfOccurence;
                rowOfMax = row;
            }
        }
        
        ans = new int[]{rowOfMax, currMax};
        return ans;
    }
}
