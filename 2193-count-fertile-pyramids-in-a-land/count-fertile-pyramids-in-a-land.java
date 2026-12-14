class Solution {
    int m;
    int n;
    public int countPyramids(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        int result = 0;
        result += countInversePyramid(grid);

        // restore grid as given
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] != 0){
                    grid[i][j] = 1;
                }
            }
        }

        Collections.reverse(Arrays.asList(grid));
        result += countInversePyramid(grid);
        return result;        
    }
    public int countInversePyramid(int[][] grid){
        int count = 0;
        for(int i=1;i<m;i++){
            for(int j=1;j<n-1;j++){
                if(grid[i][j]!=0 && grid[i-1][j]!=0){
                    grid[i][j] = 1 + Math.min(grid[i-1][j-1], grid[i-1][j+1]); // grid[i][j] is height and we update this inplace.
                    count+=grid[i][j]-1;
                }
            }
        }
        return count;
    }
}