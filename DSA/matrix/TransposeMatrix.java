public class TransposeMatrix {

    public static  int[][] transpose(int[][] a){

        int r = a.length, c = a[0].length;
        int[][] b = new int[c][r];

        for(int i = 0; i < r ; i++){
            for(int j = 0; j < c ; j++){
                b[j][i] = a[i][j];
            }
        }
        return b; 
    }
    public static void main(String[] args) {
        
        int[][] a = {
            {10,29,30},
            {40,45,55},
            {65,78,89},
            {100,110,120}
        };
        PrintMatrix.print(a);
        System.out.println("===========================");
        int[][] b = transpose(a);
        PrintMatrix.print(b);
    }
}
