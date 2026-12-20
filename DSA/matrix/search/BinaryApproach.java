package search;

public class BinaryApproach {

    public static boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int start = 0, end = m * n - 1;

        while(start <= end){

            int mid = start + (end - start)/2;
            int row = mid / n; 
            int col = mid % n;
            if(matrix[row][col] == target)
                return true;
            else if(matrix[row][col] > target)
                end = mid - 1;
            else
                start = mid + 1;
        }
        return false;
    }
    public static void main(String[] args){
        int[][] eg = {{2,4,5},{8,13,24},{25,36,39}};

        if (searchMatrix(eg, 24)) {
            System.out.println("Target Exist. ");
        } else {
            System.out.println("Target Not Exist !");
        }
    }
}
