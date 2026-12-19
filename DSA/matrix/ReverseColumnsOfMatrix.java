public class ReverseColumnsOfMatrix {
    
    public static void reverseCols(int[][] matrix){

        if(matrix == null || matrix.length == 0){
            throw new IllegalArgumentException("Matrix is either null or empty !");
        }
    
        int rows = matrix.length, cols = matrix[0].length;
        for (int i = 0; i < cols; i++) {
            int start = 0,  end = rows - 1;
            while(start < end){
                int temp = matrix[start][i];
                matrix[start][i] = matrix[end][i];
                matrix[end][i] = temp;

                start +=1; end -=1;
            }
        }
    }
    public static void main(String[] args) {
        int[][] a = {
            {10,20,30},
            {40,50,60},
            {70,80,90},
            {100,110,120}
        };
        PrintMatrix.print(a);
        System.out.println("===========================");

        reverseCols(a); 
        PrintMatrix.print(a);
    }
}
