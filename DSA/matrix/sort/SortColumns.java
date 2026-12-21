package sort;

public class SortColumns {

    public static void sortColumns(int[][] a){
        if(a == null || a.length == 0){
            throw new IllegalArgumentException("Matrix is either null or empty !");
        }
        int rows = a.length, cols = a[0].length;

        int[] temp = new int[rows];
        for (int j = 0; j < cols; j++) {
            for (int row = 0; row < rows; row++) {
                temp[row] = a[row][j];
            }
            divide(temp, 0, rows - 1);
            for (int row = 0; row < rows; row++) {
                a[row][j] = temp[row];
            }
        }
    }
    private static void divide(int[] a, int start, int end) {
        if(start < end){
			int mid= start+(end-start)/2;
			divide(a, start, mid);
			divide(a, mid+1, end);
			merge(a, start, mid, end);
		}
    }
    private static void merge(int[] a, int start, int mid, int end){
        int[] merged = new int[end-start+1];
        int idx1=start, idx2 = mid+1 , idx3 =0;

        while(idx1<= mid && idx2<= end){
            if(a[idx1]<=a[idx2])
                merged[idx3++] = a[idx1++];
            else
                merged[idx3++] = a[idx2++];
        }
        while(idx1<= mid)
            merged[idx3++] = a[idx1++];
        while(idx2 <= end)
            merged[idx3++] = a[idx2++];

        for(int i = start, j = 0 ; j < merged.length; i++, j++)
            a[i]=merged[j];
    }
    public static void main(String[] args) {
        int[][] a = {{9,23,6},{15,14,26},{18,1,12}};
        
        toMatrix(a);
        System.out.println("==================");
        sortColumns(a);
        toMatrix(a);

       
    }
    public static void toMatrix(int[][] a) {
        int row = a.length, column = a[0].length;
        for(int i = 0; i< row; i++){
            for(int j = 0; j < column; j++){
                System.out.print(a[i][j]+"\t");
            }
            System.out.println();
        }
    } 
}
