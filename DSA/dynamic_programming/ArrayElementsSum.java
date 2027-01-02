public class ArrayElementsSum {

    public static int getSum(int[] a, int idx){
        if(idx == a.length - 1){
            return a[idx];
        }
        return a[idx] + getSum(a, idx + 1);
    }
    public static void main(String[] args) {
        int[] a = {1,2,3,5,9};
        int sum = getSum(a, 0);

        System.out.println("Sum of Array Elements is : "+sum);
    }
}
