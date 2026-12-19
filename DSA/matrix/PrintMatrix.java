public class PrintMatrix {
    
    //Print or acces elements of matrix
    public static void printMatrix(int[][] a){
        int row = a.length, column = a[0].length;
        for(int i = 0; i< row; i++){
            for(int j = 0; j < column; j++){
                System.out.print(a[i][j]+"\t");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] a = {
            {10,29,30},
            {40,45,55},
            {65,78,89},
            {100,110,120}
        };

        printMatrix(a);
    }
}
