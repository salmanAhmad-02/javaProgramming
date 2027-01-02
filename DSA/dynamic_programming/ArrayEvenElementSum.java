public class ArrayEvenElementSum {
    public static int getEvenSum(int[] a, int i){
        if(i == a.length){
            return 0;
        }
        if(a[i] % 2 == 0){
            return a[i] + getEvenSum(a, i + 1);
        }
        else{
            return getEvenSum(a, i + 1);
        }
    }
    public static void main(String[] args) {
        int[] a = {1,2,3,4,9};
        System.out.println(getEvenSum(a,0));
    }
}
