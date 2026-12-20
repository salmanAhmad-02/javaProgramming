public class AddMatrices {
    
    public static int[][] addMatrices(int[][] a, int[][] b) throws IllegalDimensionsException{

        if( a == null || a.length == 0 || b == null || b.length == 0){
            throw new IllegalArgumentException("Matrix cannot be null or empty.");
        }

        int r1 = a.length, r2 = b.length;
        int c1 = a[0].length, c2 = b[0].length;

        if(r1 != r2 || c1 != c2){
            throw new IllegalDimensionsException("The Dimetion of both Matrices must be same to perform additon.");
        }
        int[][] result = new int[r1][c1];
        for(int i = 0; i < r1; i++){
            for(int j = 0; j < c2; j++){
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }
    public static void main(String[] args){
        int[][] a = {{1,2,3},{4,5,6},{8,11,10}};
        int[][] b = {{9,23,6},{14,15,26},{18,1,12}};

        try {
            int[][] res = addMatrices(a, b);
            PrintMatrix.print(res);
        } catch (IllegalDimensionsException e) {
            System.out.println(e.getMessage());
        }
    }
}
