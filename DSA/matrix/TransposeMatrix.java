/**
 * 867. Transpose Matrix
 * 
 * Given a 2D integer array matrix, return the transpose of matrix.
 * 
 * The transpose of a matrix is the matrix flipped over its main diagonal,
 * switching the matrix's row and column indices.
 * 
 * 
 * 
 * 
 * 
 * Example 1:
 * 
 * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [[1,4,7],[2,5,8],[3,6,9]]
 * Example 2:
 * 
 * Input: matrix = [[1,2,3],[4,5,6]]
 * Output: [[1,4],[2,5],[3,6]]
 * 
 * 
 * Constraints:
 * 
 * m == matrix.length
 * n == matrix[i].length
 * 1 <= m, n <= 1000
 * 1 <= m * n <= 105
 * -109 <= matrix[i][j] <= 109
 * 
 * 
 */
public class TransposeMatrix {

    public static int[][] transpose(int[][] a) {

        int r = a.length, c = a[0].length;
        int[][] b = new int[c][r];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[j][i] = a[i][j];
            }
        }
        return b;
    }

    public static void main(String[] args) {

        int[][] a = {
                { 10, 29, 30 },
                { 40, 45, 55 },
                { 65, 78, 89 },
                { 100, 110, 120 }
        };
        PrintMatrix.print(a);
        System.out.println("===========================");
        int[][] b = transpose(a);
        PrintMatrix.print(b);
    }
}
