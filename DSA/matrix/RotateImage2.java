/**
* Rotate Image 2
 * 
 */
public class RotateImage2 {

    // for(m * n ) 2D array m and n may be differ 
    public static int[][] rotate(int[][] matrix) {

        // Step-1 Transpose the matrix - But edge is the m and n are not going to be same 
        int rows = matrix.length,   cols = matrix[0].length;
        int[][] res = new int[cols][rows]; 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {          
                res[j][i] = matrix[i][j];
            }
        }
        // Step-2 Reverse the rows of the matrix
        for (int i = 0; i < res.length; i++) {

            int start = 0, end = res[i].length - 1;
            while (start < end) {
                int temp = res[i][start];
                res[i][start] = res[i][end];
                res[i][end] = temp;

                start += 1;
                end -= 1;
            }
        }
        return res;
    }

    public static void main(String[] args){

        int[][] matrix = {{10,20,30},{40,50,60},{70,80,90},{110,120,130}};
        PrintMatrix.print(matrix);
        System.out.println("====================");

        int[][] result = rotate(matrix);
        PrintMatrix.print(result);
    }
}
