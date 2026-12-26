/* 
59. Spiral Matrix II

    Given a positive integer n, generate an n x n matrix filled with elements from 1 to n2 in spiral order.

Example 1:
    Input: n = 3
    Output: [[1,2,3],[8,9,4],[7,6,5]]

Example 2:
    Input: n = 1
    Output: [[1]]

Constraints:
    1 <= n <= 20
    
*/
public class SpiralMatrix2 {

    public static int[][] generateMatrix(int n) {

        int[][] matrix = new int[n][n];
        int left = 0, right = matrix[0].length - 1;
        int top = 0, bottum = matrix.length - 1;

        int num = 1;
        while(left <= right && top <= bottum){
            for(int i = left; i <= right; i++)
                (matrix[top][i]) = num++;
            top += 1;
            for(int i = top; i <= bottum; i++)
                (matrix[i][right]) = num++;
            right -= 1;
            if(top <= bottum){
                for(int i = right; i >= left; i--)
                    (matrix[bottum][i]) = num++;
                bottum -= 1;
            }
            if(left <= right){
                for(int i = bottum; i >= top; i--)
                    (matrix[i][left]) = num++;
                left += 1;
            }
        }
        return matrix;
    }
    public static void main(String[] args) {
       int[][] m = generateMatrix(4);
       PrintMatrix.print(m);
    }
}
