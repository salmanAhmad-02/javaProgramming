package search;

public class LinearApproach {
    public static boolean searchMatrix(int[][] a, int target){
        int row = a.length, col = a[0].length;
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                if (a[i][j] == target){
                    return true;
                }
            }
        }
        return false; 
    }
    public static void main(String[] args) {
        int[][] eg = {{8,13,24},{2,4,5},{25,36,39}};

        if (searchMatrix(eg, 36)) {
            System.out.println("Target Exist. ");
        } else {
            System.out.println("Target Not Exist !");
        }
    }
}
