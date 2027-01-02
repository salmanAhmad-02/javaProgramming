public class PrintArrayElements{

    public static void forward(int[] a,int i){
        if(i==a.length)
            return;
        System.out.print(a[i]+" ");
        forward(a, i + 1);
    }
    public static void main(String[] args) {
        int[] nums = {1,3,4,6,8,5};
        
        forward(nums, 0);
        System.out.println();
        bacward(nums, 0);
    }
    public static void bacward(int[] a, int i){
        if(i == a.length){
            return;
        }
        bacward(a, i + 1);
        System.out.print(a[i]+" ");
    }
}