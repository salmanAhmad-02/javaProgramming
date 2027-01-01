/**
 * RotateImage3
 * 
 * Rotate the given matrix 90 degree anticlock wise, 
 * Left rotate 90 degree, 
 * 
*/
public class RotateImage3 {

    public static int[][] leftRotate(int[][] matrix){
        if(matrix == null || matrix.length == 0){
            throw new IllegalArgumentException("Matrix is either null or empty !");
        }
        //Step-1 transpose the matrix 
        int r = matrix.length, c = matrix[0].length;
        int[][] a = new int[c][r];
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                a[j][i] = matrix[i][j];
            }
        }
        //Reverse the columns
        r = a.length; c = a[0].length;
        for(int i = 0; i < c ; i++){
            int start = 0,  end = r - 1;
            while(start < end){
                int temp = a[start][i];
                a[start][i] = a[end][i];
                a[end][i] = temp;

                start++; end--;
            }
        }
        return a;
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};

        PrintMatrix.print(matrix);
        System.out.println();
        int[][] rotated = leftRotate(matrix);
        PrintMatrix.print(rotated);
    }
    
}
