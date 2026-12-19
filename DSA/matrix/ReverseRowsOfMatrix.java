public class ReverseRowsOfMatrix {

    public static void reverseRows(int[][] matrix){
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            int start = 0,  end = matrix[i].length - 1;
            while(start < end){
                int temp = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;

                start +=1; end -=1;
            }
        }
    }
    public static void main(String[] args) {
        int[][] a = {
            {10,20,30},
            {40,50,60},
            {70,80,90},
        };
        PrintMatrix.print(a);
        System.out.println("===========================");

        reverseRows(a); // {10,20,30}  will be {30,20,10}
        PrintMatrix.print(a);
    }
}
