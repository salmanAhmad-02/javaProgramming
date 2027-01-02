public class BiggestOfArray {
    
    public static int getBiggest(int[] a, int i){
        if(i == a.length -1){
            return a[i];
        }
        return Math.max(a[i], getBiggest(a, i+1));
    }
    public static void main(String[] args) {
        int a[] = {2,12,3,4,6,23};
        int biggest = getBiggest(a, 0);
        System.out.println("Biggets Element of Array is : "+biggest);
    }
}
