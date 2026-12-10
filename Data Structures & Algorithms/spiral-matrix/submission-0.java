class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int m = matrix.length, n = matrix[0].length;
        int left = 0, right = n-1, up = 0, down = m-1;

        while(res.size() < m*n){

            for(int i = left; i <= right && res.size()< m*n; i++){
                res.add(matrix[up][i]);
            }
            up++;

            for(int i = up; i <= down && res.size()< m*n; i++){
                res.add(matrix[i][right]);
            }
            right--;

            for(int i = right; i >= left && res.size()< m*n; i--){
                res.add(matrix[down][i]);
            }
            down--;

            for(int i = down; i>= up && res.size()< m*n; i--){
                res.add(matrix[i][left]);
            }
            left++;
        }

        return res;
    }
}
