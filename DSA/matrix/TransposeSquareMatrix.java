public class TransposeSquareMatrix {
    
    public static void transpose(int[][] a){
        int r = a.length, c = a[0].length;
        if(r != c){
            throw new IllegalArgumentException("The Dimentions of array must be same !");
        }
         for (int i = 0; i < r; i++) {
            for (int j = i; j < c; j++) {
                int temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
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
        System.out.println("=====================");
        transpose(a);
        PrintMatrix.print(a);
    }
}
