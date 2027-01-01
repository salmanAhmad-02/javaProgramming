/**
 * This class is responsible to rotate matrix 270 degree right , or 270 degree left
 * RotateImage5
 */
public class RotateImage5 {
    public static int[][] rotateRight270(int[][] matrix){
        //Rotate right 270 degree can be achieved by just rotating left 90 degree.
        if(matrix == null || matrix.length == 0){
            throw new IllegalArgumentException("Matrix is either null or empty.");
        }
        int rows = matrix.length, cols = matrix[0].length;
        int[][] res = new int[cols][rows];
        //Transpose 
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                res[j][i] = matrix[i][j];
            }
        }
        //Reverse Columns
        cols = res[0].length;
        for(int i = 0; i < cols; i++){
            int start = 0, end = res.length - 1;
            while(start < end){
                int temp = res[start][i];
                res[start][i] = res[end][i];
                res[end][i] = temp;

                start++;    end--;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        int[][] rotated = rotateRight270(matrix);

        PrintMatrix.print(matrix);
        System.out.println();
        PrintMatrix.print(rotated);
    }
}
