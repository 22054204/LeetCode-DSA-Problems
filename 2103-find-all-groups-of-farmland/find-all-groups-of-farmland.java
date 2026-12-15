class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> list = new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==0) continue;
                int right = right(land, i, j);
                int down = down(land, i, j);
                list.add(new int[]{i, j, i+down, j+right});
                markVisited(land, i, j, i+down, j+right);
            }
        }
        int[][] ans = new int[list.size()][4];
        int idx = 0;
        for(int[] array:list){
            ans[idx++] = array;
        }
        return ans;
    }
    public int right(int[][] mat, int i, int j){
        int rightCount = 0;
        while(j<mat[0].length){
            if(mat[i][j]==1){
                j++;
                rightCount++;
            }else break;
        }
        return rightCount-1;
    }
    public int down(int[][] mat, int i, int j){
        int downCount = 0;
        while(i<mat.length){
            if(mat[i][j]==1){
                i++;
                downCount++;
            }else break;
        }
        return downCount-1;
    }
    public void markVisited(int[][] mat, int i, int j, int new_i, int new_j){
        for(int a=i;a<=new_i;a++){
            for(int b=j;b<=new_j;b++){
                mat[a][b] = 0;
            }
        }
    }
}