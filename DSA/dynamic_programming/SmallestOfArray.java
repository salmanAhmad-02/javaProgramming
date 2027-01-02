public class SmallestOfArray {
    
    public static int getSmallest(int[] a, int i){
        if(i == a.length - 1){
            return a[i];
        }
        return Math.min(a[i], getSmallest(a, i + 1));
    }
    public static void main(String[] args) {
        int[] a = { 32, 2,3, 21,34,43,1,18};
        System.out.println("Smallest Element of array is : "+getSmallest(a, 0));
    }
}
