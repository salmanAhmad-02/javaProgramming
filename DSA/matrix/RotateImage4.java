/**
 * 
 * RotateImage4
 * 
 * 180 degree matrix rotation. 
 * there is two times matrix will be reversed first rows , then colums
 */
public class RotateImage4 {
    
    public static void  rotate180(int[][] matrix){

        if(matrix == null || matrix.length == 0){
            throw new IllegalArgumentException("Matrix is either null or empty");
        }
        
        //Step-1 reverse rows
        int rows = matrix.length;
        for(int i = 0; i < rows; i++){
            int start = 0, end = matrix[i].length - 1;
            while(start < end){
                int temp = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;

                start++;    end--;
            }
        }
        //Step-2 reverse columns
        int cols = matrix[0].length;
        for(int i = 0; i < cols; i++){
            int start = 0, end = matrix.length - 1;
            while(start < end){
                int temp = matrix[start][i];
                matrix[start][i] = matrix[end][i];
                matrix[end][i] = temp;

                start++;    end--;
            }
        }
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        PrintMatrix.print(matrix);
        System.out.println();
        rotate180(matrix);
        PrintMatrix.print(matrix);
    }
}
