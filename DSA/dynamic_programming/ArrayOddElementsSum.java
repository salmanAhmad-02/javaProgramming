public class ArrayOddElementsSum {
    public static int getOddSum(int[] a, int i){
        if(i == a.length)
            return 0;
        if(a[i] % 2 != 0)
            return a[i] + getOddSum(a, i + 1);
        else
            return getOddSum(a, i + 1);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,6,7};
        System.out.println("Array Odd Elements Sum is : "+getOddSum(arr,0));
    }
}
