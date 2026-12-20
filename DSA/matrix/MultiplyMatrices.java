public class MultiplyMatrices{

    public static int[][] multiplyMatrices(int[][] a, int[][] b) throws IllegalDimensionsException{

        if(a == null || a.length == 0 || b == null || b.length == 0){
            throw new IllegalArgumentException("Matrix cannot be null or empty.");
        }
        int r1 = a.length, c1 = a[0].length;    // m * n 
        int r2 = b.length, c2 = b[0].length;    // p * q 

        //Cheak n and p 
        if(c1 != r2){
            throw new IllegalDimensionsException(
                "Matrix multiplication requires columns of the first matrix to equal rows of the second matrix."
            );
        }
        //Product will be m * q 
        int[][] product = new int[r1][c2];
        for(int i = 0; i < r1; i++){
            for(int j = 0; j < c2; j++){
                for(int k = 0; k < c1; k++){
                    product[i][j] += (a[i][k] * b[k][j]);
                }
            }
        }
        return product;
    }
    public static void main(String[] args) {
        int[][] a = {{1,4,3},{4,12,6},{3,7,11}};
        int[][] b = {{2,6},{4,21},{13,17}};

        try {
            int[][] product = multiplyMatrices(a, b);
            PrintMatrix.print(product);
        } catch (IllegalArgumentException | IllegalDimensionsException e) {
            System.out.println(e.getMessage());
        }
    }
}