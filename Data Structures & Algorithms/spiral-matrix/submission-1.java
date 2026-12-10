class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int matsize = m*n;

        List<Integer> res = new ArrayList<>();
        int left = 0, right = n-1, top = 0, bottom = m-1;
        while(res.size() < matsize){
            for(int i = left; i <= right && res.size() < matsize; i++){
                res.add(matrix[top][i]);
            }
            top++;
            for(int i = top; i <= bottom && res.size() < matsize; i++){
                res.add(matrix[i][right]);
            }
            right--;
            for(int i = right; i >= left && res.size() < matsize; i--){
                res.add(matrix[bottom][i]);
            }
            bottom--;
            for(int i = bottom; i >= top && res.size() < matsize; i--){
                res.add(matrix[i][left]);
            }
            left++;
        }

        return res;
    }
}
